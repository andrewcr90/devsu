package com.devsu.banco.cuentas.infraestructure.web.dto;

import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import jakarta.validation.constraints.NotNull;

public record ReemplazarCuentaRequest(
        @NotNull(message = "El tipo de cuenta es obligatorio (AHORROS o CORRIENTE)")
        TipoCuenta tipoCuenta,

        @NotNull(message = "El estado es obligatorio")
        Boolean estado) {
}

