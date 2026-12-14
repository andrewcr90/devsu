package com.devsu.banco.cuentas.infraestructure.web.dto;

import com.devsu.banco.cuentas.application.result.MovimientoDetalle;
import com.devsu.banco.cuentas.infraestructure.persistence.entity.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MovimientoResponse(UUID id, String numeroCuenta, LocalDateTime fecha, TipoMovimiento tipoMovimiento,
                                 BigDecimal valor, BigDecimal saldo, String descripcion) {

    public static MovimientoResponse desde(MovimientoDetalle d) {
        var m = d.movimiento();
        return new MovimientoResponse(m.getId(), d.numeroCuenta(), m.getFecha(), m.getTipoMovimiento(),
                m.getValor(), m.getSaldo(), m.getDescripcion());
    }
}