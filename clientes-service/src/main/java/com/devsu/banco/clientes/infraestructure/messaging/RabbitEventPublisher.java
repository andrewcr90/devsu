package com.devsu.banco.clientes.infraestructure.messaging;

import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Slf4j
@Component
public class RabbitEventPublisher implements ClienteEventPublisherPort {

    private final RabbitTemplate rabbitTemplate;

    public RabbitEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publicar(ClienteEvento evento) {
        ClienteEventMessage mensaje = ClienteEventMessage.desde(evento);
        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    enviar(mensaje);
                }
            });
        } else {
            enviar(mensaje);
        }
    }

    private void enviar(ClienteEventMessage mensaje) {
        try {
            rabbitTemplate.convertAndSend(RabbitMqConfig.CLIENTES_EXCHANGE,
                    RabbitMqConfig.CLIENTE_ROUTING_KEY, mensaje);
            log.info("Evento {} publicado para cliente {}", mensaje.tipo(), mensaje.clienteId());
        } catch (AmqpException ex) {
            log.error("No se pudo publicar el evento {} del cliente {}", mensaje.tipo(), mensaje.clienteId(), ex);
        }
    }
}
