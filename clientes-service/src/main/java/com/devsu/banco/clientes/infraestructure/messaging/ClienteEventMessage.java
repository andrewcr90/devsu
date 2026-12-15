package com.devsu.banco.clientes.infraestructure.messaging;

import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort;

import java.util.UUID;

public record ClienteEventMessage(String tipo, UUID clienteId, String identificacion, String nombre, boolean estado) {

    public static ClienteEventMessage desde(ClienteEventPublisherPort.ClienteEvento e) {
        return new ClienteEventMessage(e.tipo().name(), e.clienteId(), e.identificacion(), e.nombre(), e.estado());
    }
}
