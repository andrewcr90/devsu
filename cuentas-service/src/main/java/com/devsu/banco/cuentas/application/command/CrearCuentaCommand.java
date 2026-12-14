package com.devsu.banco.cuentas.application.command;

import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;

import java.math.BigDecimal;
import java.util.UUID;

public record CrearCuentaCommand(String numeroCuenta, TipoCuenta tipoCuenta, BigDecimal saldoInicial,
                                 boolean estado, UUID clienteId) {
}