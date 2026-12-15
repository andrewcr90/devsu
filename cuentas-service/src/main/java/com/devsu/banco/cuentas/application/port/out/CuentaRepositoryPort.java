package com.devsu.banco.cuentas.application.port.out;

import com.devsu.banco.cuentas.domain.model.Cuenta;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CuentaRepositoryPort {

    Cuenta guardar(Cuenta cuenta);

    Optional<Cuenta> buscarPorNumero(String numeroCuenta);

    Optional<Cuenta> buscarPorNumeroConBloqueo(String numeroCuenta);

    boolean existePorNumero(String numeroCuenta);

    List<Cuenta> listarTodas();

    List<Cuenta> listarPorCliente(UUID clienteId);

    List<Cuenta> buscarPorIds(Collection<UUID> ids);

}
