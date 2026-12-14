package com.devsu.banco.clientes.infraestructure.persistence;

import com.devsu.banco.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.banco.clientes.domain.model.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository jpa;
    private final ClientePersistenceMapper mapper;

    @Override
    public Cliente guardar(Cliente cliente) {
        return mapper.toDomain(jpa.save(mapper.toEntity(cliente)));
    }

    @Override
    public Optional<Cliente> buscarPorIdentificacion(String identificacion) {
        return jpa.findByIdentificacion(identificacion).map(mapper::toDomain);
    }

    @Override
    public boolean existePorIdentificacion(String identificacion) {

        return jpa.existsByIdentificacion(identificacion);
    }

    @Override
    public List<Cliente> listarTodos() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }
}

