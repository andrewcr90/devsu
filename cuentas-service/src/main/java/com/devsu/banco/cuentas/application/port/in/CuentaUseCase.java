package com.devsu.banco.cuentas.application.port.in;

import com.devsu.banco.cuentas.application.command.CrearCuentaCommand;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;

import java.util.List;


public interface CuentaUseCase {

    Cuenta crear(CrearCuentaCommand comando);

    List<Cuenta> listar();

    Cuenta buscarPorNumero(String numeroCuenta);

    Cuenta reemplazar(String numeroCuenta, TipoCuenta tipoCuenta, boolean estado);

    Cuenta actualizarParcialmente(String numeroCuenta, TipoCuenta tipoCuenta, Boolean estado);
}
