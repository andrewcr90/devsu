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
    public boolean existePorNumero(String numeroCuenta) {

        return jpa.existsByNumeroCuenta(numeroCuenta);
    }


}
