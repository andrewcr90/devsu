package com.devsu.banco.cuentas.application.port.out;

import com.devsu.banco.cuentas.domain.model.Cuenta;


public interface CuentaRepositoryPort {

    Cuenta guardar(Cuenta cuenta);

    boolean existePorNumero(String numeroCuenta);

}
