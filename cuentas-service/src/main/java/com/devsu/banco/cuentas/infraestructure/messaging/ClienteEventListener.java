package com.devsu.banco.cuentas.infraestructure.messaging;

import com.devsu.banco.cuentas.application.command.SincronizarClienteCommand;
import com.devsu.banco.cuentas.application.port.in.ClienteSyncUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/** Adaptador de entrada: consume los eventos de clientes y mantiene la copia local del cliente. */
@Slf4j
@Component
public class ClienteEventListener {

    private final ClienteSyncUseCase sincronizacion;

    public ClienteEventListener(ClienteSyncUseCase sincronizacion) {
        this.sincronizacion = sincronizacion;
    }

    @RabbitListener(queues = RabbitMqConfig.CLIENTES_QUEUE)
    public void alRecibirEventoDeCliente(ClienteEventMessage mensaje) {
        log.info("Evento {} recibido para cliente {}", mensaje.tipo(), mensaje.clienteId());
        sincronizacion.sincronizar(new SincronizarClienteCommand(
                mensaje.clienteId(), mensaje.identificacion(), mensaje.nombre(), mensaje.estado()));
    }
}