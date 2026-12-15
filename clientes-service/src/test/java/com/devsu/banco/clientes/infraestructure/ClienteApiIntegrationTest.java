package com.devsu.banco.clientes.infraestructure;


import org.junit.jupiter.api.Test;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class ClienteApiIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Container
    @ServiceConnection
    static RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3.13-management-alpine");

    @Autowired
    MockMvc mockMvc;

    private static final String NUEVO_CLIENTE = """
            {"identificacion":"1700000099","nombre":"Ana Torres","genero":"FEMENINO","edad":30,
             "direccion":"Av. Principal 123","telefono":"0987654321","contrasena":"Clave#1234"}
            """;

    @Test
    void flujoCompletoDelCliente() throws Exception {
        // Crear Cliente
        mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON).content(NUEVO_CLIENTE))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.clienteId").isNotEmpty())
                .andExpect(jsonPath("$.estado").value(true))
                .andExpect(jsonPath("$.contrasena").doesNotExist());

        mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON).content(NUEVO_CLIENTE))
                .andExpect(status().isConflict());

        mockMvc.perform(get("/api/clientes/1700000099"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana Torres"));

        mockMvc.perform(put("/api/clientes/1700000099").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre":"Ana Torres Ruiz","genero":"FEMENINO","edad":31,
                                 "direccion":"Calle 2","telefono":"0911111111","estado":true}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana Torres Ruiz"))
                .andExpect(jsonPath("$.telefono").value("0911111111"));

        mockMvc.perform(patch("/api/clientes/1700000099").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"telefono\":\"0922222222\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.telefono").value("0922222222"))
                .andExpect(jsonPath("$.nombre").value("Ana Torres Ruiz"));

        mockMvc.perform(patch("/api/clientes/1700000099/contrasena").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contrasenaActual\":\"incorrecta\",\"contrasenaNueva\":\"Otra#Clave9\"}"))
                .andExpect(status().isBadRequest());
        mockMvc.perform(patch("/api/clientes/1700000099/contrasena").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contrasenaActual\":\"Clave#1234\",\"contrasenaNueva\":\"Otra#Clave9\"}"))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/api/clientes/1700000099")).andExpect(status().isNoContent());
        mockMvc.perform(get("/api/clientes/1700000099"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value(false));
    }

    @Test
    void rechazaContrasenaSinCaracterEspecial() throws Exception {
        mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"identificacion":"1700000098","nombre":"Luis","genero":"MASCULINO",
                                 "direccion":"Dir","telefono":"0987654321","contrasena":"Sinespecial1"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("carácter especial")));
    }

    @Test
    void clienteInexistenteDevuelve404() throws Exception {
        mockMvc.perform(get("/api/clientes/0000000000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
