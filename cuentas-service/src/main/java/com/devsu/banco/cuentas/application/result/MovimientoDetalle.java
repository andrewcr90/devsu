package com.devsu.banco.cuentas.application.result;

import com.devsu.banco.cuentas.domain.model.Movimiento;

public record MovimientoDetalle(Movimiento movimiento, String numeroCuenta) {
}