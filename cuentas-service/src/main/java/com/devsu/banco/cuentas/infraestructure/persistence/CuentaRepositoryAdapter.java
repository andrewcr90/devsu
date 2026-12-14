package com.devsu.banco.cuentas.infraestructure.persistence;


import com.devsu.banco.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CuentaRepositoryAdapter implements CuentaRepositoryPort {

    private final CuentaJpaRepository jpa;
    private final CuentaPersistenceMapper mapper;

    @Override
    public Cuenta guardar(Cuenta cuenta) {
        return mapper.toDomain(jpa.save(mapper.toEntity(cuenta)));
    }

    @Override
    public Optional<Cuenta> buscarPorNumero(String numeroCuenta) {
        return jpa.findByNumeroCuenta(numeroCuenta).map(mapper::toDomain);
    }

    @Override
    public Optional<Cuenta> buscarPorNumeroConBloqueo(String numeroCuenta) {
        return jpa.buscarConBloqueo(numeroCuenta).map(mapper::toDomain);
    }

    @Override
    public boolean existePorNumero(String numeroCuenta) {
        return jpa.existsByNumeroCuenta(numeroCuenta);
    }

    @Override
    public List<Cuenta> listarTodas() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Cuenta> listarPorCliente(UUID clienteId) {
        return jpa.findByClienteIdOrderByNumeroCuenta(clienteId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Cuenta> buscarPorIds(Collection<UUID> ids) {
        return jpa.findAllById(ids).stream().map(mapper::toDomain).toList();
    }

}
