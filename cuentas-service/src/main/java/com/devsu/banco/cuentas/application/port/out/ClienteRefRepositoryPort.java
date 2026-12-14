package com.devsu.banco.cuentas.application.port.out;

import com.devsu.banco.cuentas.domain.model.ClienteRef;

import java.util.Optional;
import java.util.UUID;

public interface ClienteRefRepositoryPort {
    ClienteRef guardar(ClienteRef cliente);

    Optional<ClienteRef> buscarPorId(UUID clienteId);

    Optional<ClienteRef> buscarPorIdentificacion(String identificacion);

}
