package com.devsu.banco.cuentas.infraestructure.persistence;

import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ClienteRefRepositoryAdapter implements ClienteRefRepositoryPort {

    private final ClienteRefJpaRepository jpa;
    private final ClienteRefPersistenceMapper mapper;

    @Override
    public ClienteRef guardar(ClienteRef cliente) {
        return mapper.toDomain(jpa.save(mapper.toEntity(cliente)));
    }

    @Override
    public Optional<ClienteRef> buscarPorId(UUID clienteId) {
        return jpa.findById(clienteId).map(mapper::toDomain);
    }

    @Override
    public Optional<ClienteRef> buscarPorIdentificacion(String identificacion) {
        return jpa.findByIdentificacion(identificacion).map(mapper::toDomain);
    }
}
