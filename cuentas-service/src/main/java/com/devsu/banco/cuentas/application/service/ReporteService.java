package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.port.in.ReporteUseCase;
import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte;
import com.devsu.banco.cuentas.domain.exception.ClienteNoEncontradoException;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.domain.model.Movimiento;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte.MovimientoReporte;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte.ClienteInfo;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ReporteService implements ReporteUseCase {

    private final ClienteRefRepositoryPort clientes;
    private final CuentaRepositoryPort cuentas;
    private final MovimientoRepositoryPort movimientos;

    public ReporteService(ClienteRefRepositoryPort clientes, CuentaRepositoryPort cuentas, MovimientoRepositoryPort movimientos) {
        this.clientes = clientes;
        this.cuentas = cuentas;
        this.movimientos = movimientos;
    }

    @Override
    public EstadoCuentaReporte generarEstadoCuenta(String identificacionCliente, LocalDate desde, LocalDate hasta) {
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la fecha final");
        }
        ClienteRef cliente = clientes.buscarPorIdentificacion(identificacionCliente)
                .orElseThrow(() -> new ClienteNoEncontradoException(identificacionCliente));

        List<Cuenta> cuentasCliente = cuentas.listarPorCliente(cliente.clienteId());
        Map<UUID, Cuenta> porId = cuentasCliente.stream()
                .collect(Collectors.toMap(Cuenta::getId, Function.identity()));

        List<Movimiento> movs = cuentasCliente.isEmpty()
                ? List.of()
                : movimientos.listarPorCuentasEnRango(porId.keySet(), desde.atStartOfDay(),
                hasta.plusDays(1).atStartOfDay());

        List<EstadoCuentaReporte.CuentaResumen> resumen = cuentasCliente.stream()
                .map(c -> new EstadoCuentaReporte.CuentaResumen(c.getNumeroCuenta(), c.getTipoCuenta(), c.getSaldoInicial(),
                        c.getSaldoDisponible(), c.isEstado()))
                .toList();

        List<EstadoCuentaReporte.MovimientoReporte> detalle = movs.stream().map(m -> {
            Cuenta c = porId.get(m.getCuentaId());
            return new MovimientoReporte(m.getFecha(), cliente.nombre(), c.getNumeroCuenta(), c.getTipoCuenta(),
                    c.getSaldoInicial(), c.isEstado(), m.getValor(), m.getSaldo());
        }).toList();

        return new EstadoCuentaReporte(
                new ClienteInfo(cliente.clienteId(), cliente.identificacion(), cliente.nombre()),
                desde, hasta, resumen, detalle);
    }
}
