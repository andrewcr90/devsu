package com.devsu.banco.cuentas.infraestructure.web.dto;

import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;

public record ActualizarCuentaRequest(
        TipoCuenta tipoCuenta, Boolean estado) {
}
