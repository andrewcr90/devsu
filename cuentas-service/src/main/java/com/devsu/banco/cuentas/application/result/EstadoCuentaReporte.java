package com.devsu.banco.cuentas.application.result;

import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record EstadoCuentaReporte(ClienteInfo cliente, LocalDate desde, LocalDate hasta,
                                  List<CuentaResumen> cuentas, List<MovimientoReporte> movimientos) {

    public record ClienteInfo(UUID clienteId, String identificacion, String nombre) {
    }

    public record CuentaResumen(String numeroCuenta, TipoCuenta tipo, BigDecimal saldoInicial,
                                BigDecimal saldoDisponible, boolean estado) {
    }

    public record MovimientoReporte(LocalDateTime fecha, String cliente, String numeroCuenta, TipoCuenta tipo,
                                    BigDecimal saldoInicial, boolean estado, BigDecimal movimiento,
                                    BigDecimal saldoDisponible) {
    }
}
