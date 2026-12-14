package com.devsu.banco.cuentas.application.command;

import java.math.BigDecimal;

public record RegistrarMovimientoCommand(
        String numeroCuenta, BigDecimal valor, String descripcion) {
}
