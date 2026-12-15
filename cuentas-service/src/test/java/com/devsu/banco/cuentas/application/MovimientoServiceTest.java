package com.devsu.banco.cuentas.application;


import com.devsu.banco.cuentas.application.command.RegistrarMovimientoCommand;
import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.banco.cuentas.application.result.MovimientoDetalle;
import com.devsu.banco.cuentas.application.service.MovimientoService;
import com.devsu.banco.cuentas.domain.exception.ClienteInactivoException;
import com.devsu.banco.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.banco.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.domain.model.Movimiento;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovimientoServiceTest {

    private static final Clock RELOJ_FIJO = Clock.fixed(Instant.parse("2022-02-10T10:00:00Z"), ZoneOffset.UTC);

    @Mock CuentaRepositoryPort cuentas;
    @Mock MovimientoRepositoryPort movimientos;
    @Mock ClienteRefRepositoryPort clientes;

    private MovimientoService service() {
        return new MovimientoService(cuentas, movimientos, clientes, RELOJ_FIJO);
    }

    private Cuenta cuentaDe(UUID clienteId, String saldo) {
        return Cuenta.crear("225487", TipoCuenta.CORRIENTE, new BigDecimal(saldo), true, clienteId);
    }

    @Test
    void registrarDepositoActualizaSaldoYGuardaMovimientoConLaHoraDelReloj() {
        UUID clienteId = UUID.randomUUID();
        Cuenta cuenta = cuentaDe(clienteId, "100");
        when(cuentas.buscarPorNumeroConBloqueo("225487")).thenReturn(Optional.of(cuenta));
        when(clientes.buscarPorId(clienteId))
                .thenReturn(Optional.of(new ClienteRef(clienteId, "1700000002", "Marianela Montalvo", true)));
        when(movimientos.guardar(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        MovimientoDetalle detalle = service().registrar(
                new RegistrarMovimientoCommand("225487", new BigDecimal("600"), "Depósito"));

        assertThat(detalle.movimiento().getSaldo()).isEqualByComparingTo("700");
        assertThat(detalle.movimiento().getFecha()).isEqualTo(LocalDateTime.of(2022, 2, 10, 10, 0));
        assertThat(detalle.numeroCuenta()).isEqualTo("225487");
        verify(cuentas).guardar(cuenta);
    }

    @Test
    void retiroSinSaldoNoGuardaNada() {
        UUID clienteId = UUID.randomUUID();
        Cuenta cuenta = cuentaDe(clienteId, "100");
        when(cuentas.buscarPorNumeroConBloqueo("225487")).thenReturn(Optional.of(cuenta));
        when(clientes.buscarPorId(clienteId))
                .thenReturn(Optional.of(new ClienteRef(clienteId, "1700000002", "Marianela Montalvo", true)));

        assertThatThrownBy(() -> service().registrar(
                new RegistrarMovimientoCommand("225487", new BigDecimal("-500"), null)))
                .isInstanceOf(SaldoNoDisponibleException.class)
                .hasMessage("Saldo no disponible");

        verify(movimientos, never()).guardar(any());
        verify(cuentas, never()).guardar(any());
    }

    @Test
    void clienteInactivoNoPuedeMover() {
        UUID clienteId = UUID.randomUUID();
        when(cuentas.buscarPorNumeroConBloqueo("225487")).thenReturn(Optional.of(cuentaDe(clienteId, "100")));
        when(clientes.buscarPorId(clienteId))
                .thenReturn(Optional.of(new ClienteRef(clienteId, "1700000002", "Marianela Montalvo", false)));

        assertThatThrownBy(() -> service().registrar(
                new RegistrarMovimientoCommand("225487", BigDecimal.TEN, null)))
                .isInstanceOf(ClienteInactivoException.class);
    }

    @Test
    void cuentaInexistenteLanzaExcepcion() {
        when(cuentas.buscarPorNumeroConBloqueo("000")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service().registrar(new RegistrarMovimientoCommand("000", BigDecimal.TEN, null)))
                .isInstanceOf(CuentaNoEncontradaException.class);
    }
}
