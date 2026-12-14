package com.devsu.banco.clientes.application.port.out;

import java.util.UUID;

public interface ClienteEventPublisherPort {

    void publicar(ClienteEvento evento);

    enum TipoEvento { CREADO, ACTUALIZADO, ELIMINADO }

    record ClienteEvento(TipoEvento tipo, UUID clienteId, String identificacion, String nombre, boolean estado) {
    }
}
