package com.devsu.banco.cuentas.infraestructure.web.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record RegistrarMovimientoRequest(
        @NotBlank(message = "El número de cuenta es obligatorio")
        String numeroCuenta,

        @NotNull(message = "El valor es obligatorio")
        @Digits(integer = 15, fraction = 2, message = "El valor admite hasta 2 decimales")
        BigDecimal valor,

        @Size(max = 200, message = "La descripción admite máximo 200 caracteres")
        String descripcion) {
}
