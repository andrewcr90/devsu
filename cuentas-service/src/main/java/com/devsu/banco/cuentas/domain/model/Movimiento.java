package com.devsu.banco.cuentas.domain.model;


import com.devsu.banco.cuentas.infraestructure.persistence.entity.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Movimiento {

    private final UUID id;
    private final UUID cuentaId;
    private final LocalDateTime fecha;
    private final TipoMovimiento tipoMovimiento;
    private final BigDecimal valor;
    private final BigDecimal saldo;
    private String descripcion;

    private Movimiento(UUID id, UUID cuentaId, LocalDateTime fecha, TipoMovimiento tipoMovimiento,
                       BigDecimal valor, BigDecimal saldo, String descripcion) {
        this.id = id;
        this.cuentaId = cuentaId;
        this.fecha = fecha;
        this.tipoMovimiento = tipoMovimiento;
        this.valor = valor;
        this.saldo = saldo;
        this.descripcion = descripcion;
    }

    static Movimiento crear(UUID cuentaId, LocalDateTime fecha, TipoMovimiento tipo, BigDecimal valor,
                            BigDecimal saldo, String descripcion) {
        return new Movimiento(UUID.randomUUID(), cuentaId, fecha, tipo, valor, saldo, descripcion);
    }

    public static Movimiento reconstruir(UUID id, UUID cuentaId, LocalDateTime fecha, TipoMovimiento tipo,
                                         BigDecimal valor, BigDecimal saldo, String descripcion) {
        return new Movimiento(id, cuentaId, fecha, tipo, valor, saldo, descripcion);
    }

    public void actualizarDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public UUID getId() { return id; }
    public UUID getCuentaId() { return cuentaId; }
    public LocalDateTime getFecha() { return fecha; }
    public TipoMovimiento getTipoMovimiento() { return tipoMovimiento; }
    public BigDecimal getValor() { return valor; }
    public BigDecimal getSaldo() { return saldo; }
    public String getDescripcion() { return descripcion; }
}
