package com.devsu.banco.cuentas.infraestructure.web.dto;

import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;

import java.math.BigDecimal;
import java.util.UUID;

public record CuentaResponse(String numeroCuenta, TipoCuenta tipoCuenta, BigDecimal saldoInicial,
                             BigDecimal saldoDisponible, boolean estado, UUID clienteId) {

    public static CuentaResponse desde(Cuenta c) {
        return new CuentaResponse(c.getNumeroCuenta(), c.getTipoCuenta(), c.getSaldoInicial(),
                c.getSaldoDisponible(), c.isEstado(), c.getClienteId());
    }
}