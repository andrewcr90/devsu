package com.devsu.banco.cuentas.infraestructure;


import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class CuentasApiIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Container
    @ServiceConnection
    static RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3.13-management-alpine");

    @Autowired MockMvc mockMvc;
    @Autowired RabbitTemplate rabbitTemplate;
    @Autowired ClienteRefRepositoryPort clientes;

    @Test
    void flujoCompletoConEventoAsincronoDeCliente() throws Exception {
        UUID clienteId = UUID.randomUUID();

        rabbitTemplate.convertAndSend("clientes.exchange", "cliente.evento", Map.of(
                "tipo", "CREADO", "clienteId", clienteId.toString(), "identificacion", "1700000050",
                "nombre", "Marianela Montalvo", "estado", true));
        await().atMost(Duration.ofSeconds(15)).until(() -> clientes.buscarPorId(clienteId).isPresent());

        mockMvc.perform(post("/api/cuentas").contentType(MediaType.APPLICATION_JSON).content("""
                        {"numeroCuenta":"225487","tipoCuenta":"CORRIENTE","saldoInicial":100,"clienteId":"%s"}
                        """.formatted(clienteId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.saldoDisponible").value(100.0));

        mockMvc.perform(post("/api/movimientos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"numeroCuenta\":\"225487\",\"valor\":600,\"descripcion\":\"Deposito de 600\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipoMovimiento").value("DEPOSITO"))
                .andExpect(jsonPath("$.saldo").value(700.0));

        mockMvc.perform(post("/api/movimientos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"numeroCuenta\":\"225487\",\"valor\":-5000}"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.message").value("Saldo no disponible"));

        mockMvc.perform(get("/api/cuentas/225487"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.saldoDisponible").value(700.0));

        String hoy = LocalDate.now().toString();
        mockMvc.perform(get("/api/reportes").param("fecha", hoy + "," + hoy).param("cliente", "1700000050"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cliente.nombre").value("Marianela Montalvo"))
                .andExpect(jsonPath("$.cuentas", hasSize(1)))
                .andExpect(jsonPath("$.cuentas[0].saldoDisponible").value(700.0))
                .andExpect(jsonPath("$.movimientos", hasSize(1)))
                .andExpect(jsonPath("$.movimientos[0].movimiento").value(600.0));
    }

    @Test
    void noPermiteCrearCuentaParaUnClienteDesconocido() throws Exception {
        mockMvc.perform(post("/api/cuentas").contentType(MediaType.APPLICATION_JSON).content("""
                        {"numeroCuenta":"999999","tipoCuenta":"AHORROS","saldoInicial":0,"clienteId":"%s"}
                        """.formatted(UUID.randomUUID())))
                .andExpect(status().isNotFound());
    }

    @Test
    void elReporteValidaElFormatoDeFechas() throws Exception {
        mockMvc.perform(get("/api/reportes").param("fecha", "10/02/2022").param("cliente", "1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void elMovimientoSoloPermiteEditarLaDescripcion() throws Exception {
        mockMvc.perform(patch("/api/movimientos/{id}", UUID.randomUUID())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"descripcion\":\"x\"}"))
                .andExpect(status().isNotFound());
    }
}

