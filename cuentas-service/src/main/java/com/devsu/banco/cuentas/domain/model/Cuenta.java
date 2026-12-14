package com.devsu.banco.cuentas.domain.model;

import com.devsu.banco.cuentas.infraestructure.persistence.entity.TipoMovimiento;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.devsu.banco.cuentas.domain.exception.CuentaInactivaException;
import com.devsu.banco.cuentas.domain.exception.SaldoNoDisponibleException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor(force = true)
public class Cuenta {
    private final UUID id;
    private final String numeroCuenta;
    private final BigDecimal saldoInicial;
    private final UUID clienteId;
    private TipoCuenta tipoCuenta;
    private BigDecimal saldoDisponible;
    private boolean estado;

    private Cuenta(UUID id, String numeroCuenta, TipoCuenta tipoCuenta, BigDecimal saldoInicial,
                   BigDecimal saldoDisponible, boolean estado, UUID clienteId) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta es obligatorio");
        }
        if (tipoCuenta == null) {
            throw new IllegalArgumentException("El tipo de cuenta es obligatorio");
        }
        if (clienteId == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (saldoInicial == null || saldoInicial.signum() < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.id = id;
        this.numeroCuenta = numeroCuenta.trim();
        this.tipoCuenta = tipoCuenta;
        this.saldoInicial = saldoInicial.setScale(2, RoundingMode.HALF_UP);
        this.saldoDisponible = saldoDisponible.setScale(2, RoundingMode.HALF_UP);
        this.estado = estado;
        this.clienteId = clienteId;
    }

    public static Cuenta crear(String numeroCuenta, TipoCuenta tipoCuenta, BigDecimal saldoInicial,
                               boolean estado, UUID clienteId) {
        BigDecimal inicial = saldoInicial == null ? BigDecimal.ZERO : saldoInicial;
        return new Cuenta(UUID.randomUUID(), numeroCuenta, tipoCuenta, inicial, inicial, estado, clienteId);
    }

    public static Cuenta reconstruir(UUID id, String numeroCuenta, TipoCuenta tipoCuenta,
                                     BigDecimal saldoInicial, BigDecimal saldoDisponible,
                                     boolean estado, UUID clienteId) {
        return new Cuenta(id, numeroCuenta, tipoCuenta, saldoInicial, saldoDisponible, estado, clienteId);
    }


    public void reemplazarDatos(TipoCuenta tipoCuenta, boolean estado) {
        if (tipoCuenta == null) {
            throw new IllegalArgumentException("El tipo de cuenta es obligatorio");
        }
        this.tipoCuenta = tipoCuenta;
        this.estado = estado;
    }

    public void actualizarParcialmente(TipoCuenta tipoCuenta, Boolean estado) {
        if (tipoCuenta != null) {
            this.tipoCuenta = tipoCuenta;
        }
        if (estado != null) {
            this.estado = estado;
        }
    }

    public UUID getId() { return id; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public TipoCuenta getTipoCuenta() { return tipoCuenta; }
    public BigDecimal getSaldoInicial() { return saldoInicial; }
    public BigDecimal getSaldoDisponible() { return saldoDisponible; }
    public boolean isEstado() { return estado; }
    public UUID getClienteId() { return clienteId; }

    /**
     * Registra un movimiento y actualiza el saldo disponible.
     *
     * @param valor positivo = depósito, negativo = retiro
     * @throws CuentaInactivaException    si la cuenta está inactiva
     * @throws SaldoNoDisponibleException si un retiro supera el saldo disponible
     */
    public Movimiento registrarMovimiento(BigDecimal valor, String descripcion, LocalDateTime fecha) {
        if (!estado) {
            throw new CuentaInactivaException(numeroCuenta);
        }
        if (valor == null || valor.signum() == 0) {
            throw new IllegalArgumentException("El valor del movimiento debe ser distinto de cero");
        }
        BigDecimal valorNormalizado = valor.setScale(2, RoundingMode.HALF_UP);
        BigDecimal nuevoSaldo = saldoDisponible.add(valorNormalizado);
        if (nuevoSaldo.signum() < 0) {
            throw new SaldoNoDisponibleException();
        }
        this.saldoDisponible = nuevoSaldo;
        TipoMovimiento tipo = valorNormalizado.signum() > 0 ? TipoMovimiento.DEPOSITO : TipoMovimiento.RETIRO;
        return Movimiento.crear(id, fecha, tipo, valorNormalizado, nuevoSaldo, descripcion);
    }

}

