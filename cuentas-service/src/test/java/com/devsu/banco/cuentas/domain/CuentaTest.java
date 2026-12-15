package com.devsu.banco.cuentas.domain;


import com.devsu.banco.cuentas.domain.exception.CuentaInactivaException;
import com.devsu.banco.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.domain.model.Movimiento;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import com.devsu.banco.cuentas.domain.model.TipoMovimiento;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CuentaTest {

    private static final LocalDateTime AHORA = LocalDateTime.of(2022, 2, 10, 10, 0);

    private Cuenta cuenta(String saldoInicial) {
        return Cuenta.crear("225487", TipoCuenta.CORRIENTE, new BigDecimal(saldoInicial), true, UUID.randomUUID());
    }

    @Test
    void depositoAumentaSaldo() {
        Cuenta cuenta = cuenta("100");

        Movimiento mov = cuenta.registrarMovimiento(new BigDecimal("600"), "Depósito", AHORA);

        assertThat(mov.getTipoMovimiento()).isEqualTo(TipoMovimiento.DEPOSITO);
        assertThat(mov.getSaldo()).isEqualByComparingTo("700");
        assertThat(cuenta.getSaldoDisponible()).isEqualByComparingTo("700");
        assertThat(cuenta.getSaldoInicial()).isEqualByComparingTo("100");
    }

    @Test
    void retiroReduceSaldo() {
        Cuenta cuenta = cuenta("540");

        Movimiento mov = cuenta.registrarMovimiento(new BigDecimal("-540"), "Retiro", AHORA);

        assertThat(mov.getTipoMovimiento()).isEqualTo(TipoMovimiento.RETIRO);
        assertThat(mov.getValor()).isEqualByComparingTo("-540");
        assertThat(cuenta.getSaldoDisponible()).isEqualByComparingTo("0");
    }

    @Test
    void retiroSinSaldoLanzaExcepcion() {
        Cuenta cuenta = cuenta("100");

        assertThatThrownBy(() -> cuenta.registrarMovimiento(new BigDecimal("-100.01"), null, AHORA))
                .isInstanceOf(SaldoNoDisponibleException.class)
                .hasMessage("Saldo no disponible");

        assertThat(cuenta.getSaldoDisponible()).isEqualByComparingTo("100");
    }

    @Test
    void rechazaMovimientoConValorCero() {
        Cuenta cuenta = cuenta("100");

        assertThatThrownBy(() -> cuenta.registrarMovimiento(BigDecimal.ZERO, null, AHORA))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rechazaMovimientosEnCuentaInactiva() {
        Cuenta cuenta = cuenta("100");
        cuenta.actualizarParcialmente(null, false);

        assertThatThrownBy(() -> cuenta.registrarMovimiento(BigDecimal.TEN, null, AHORA))
                .isInstanceOf(CuentaInactivaException.class);
    }

    @Test
    void elSaldoInicialNoPuedeSerNegativo() {
        assertThatThrownBy(() -> Cuenta.crear("1", TipoCuenta.AHORROS, new BigDecimal("-1"), true, UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
