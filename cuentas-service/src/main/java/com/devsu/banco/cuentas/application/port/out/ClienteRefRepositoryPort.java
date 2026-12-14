package com.devsu.banco.cuentas.application.port.out;

import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.domain.model.Cuenta;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClienteRefRepositoryPort {

    ClienteRef guardar(ClienteRef cliente);

    Optional<ClienteRef> buscarPorId(UUID clienteId);

    Optional<ClienteRef> buscarPorIdentificacion(String identificacion);

}
