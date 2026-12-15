package com.devsu.banco.cuentas.infraestructure.web.dto;


import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public record CrearCuentaRequest(
        @NotBlank(message = "El número de cuenta es obligatorio")
        @Pattern(regexp = "\\d{1,20}", message = "El número de cuenta debe contener solo dígitos (máximo 20)")
        String numeroCuenta,

        @NotNull(message = "El tipo de cuenta es obligatorio (AHORROS o CORRIENTE)")
        TipoCuenta tipoCuenta,

        @NotNull(message = "El saldo inicial es obligatorio")
        @PositiveOrZero(message = "El saldo inicial no puede ser negativo")
        @Digits(integer = 15, fraction = 2, message = "El saldo inicial admite hasta 2 decimales")
        BigDecimal saldoInicial,

        Boolean estado,

        @NotNull(message = "El clienteId es obligatorio")
        UUID clienteId) {
}
