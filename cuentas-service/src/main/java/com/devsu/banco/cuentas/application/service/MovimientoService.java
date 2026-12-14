package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.command.RegistrarMovimientoCommand;
import com.devsu.banco.cuentas.application.port.in.MovimientoUseCase;
import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.banco.cuentas.application.result.MovimientoDetalle;
import com.devsu.banco.cuentas.domain.exception.ClienteInactivoException;
import com.devsu.banco.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.banco.cuentas.domain.exception.MovimientoNoEncontradoException;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.domain.model.Movimiento;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class MovimientoService implements MovimientoUseCase {

    private final CuentaRepositoryPort cuentas;
    private final MovimientoRepositoryPort movimientos;
    private final ClienteRefRepositoryPort clientes;
    private final Clock reloj;

    public MovimientoService(CuentaRepositoryPort cuentas, MovimientoRepositoryPort movimientos,
                             ClienteRefRepositoryPort clientes, Clock reloj) {
        this.cuentas = cuentas;
        this.movimientos = movimientos;
        this.clientes = clientes;
        this.reloj = reloj;
    }

    @Override
    public MovimientoDetalle registrar(RegistrarMovimientoCommand c) {
        Cuenta cuenta = cuentas.buscarPorNumeroConBloqueo(c.numeroCuenta())
                .orElseThrow(() -> new CuentaNoEncontradaException(c.numeroCuenta()));

        ClienteRef cliente = clientes.buscarPorId(cuenta.getClienteId()).orElse(null);
        if (cliente != null && !cliente.estado()) {
            throw new ClienteInactivoException(cliente.identificacion());
        }

        Movimiento movimiento = cuenta.registrarMovimiento(c.valor(), c.descripcion(), LocalDateTime.now(reloj));
        cuentas.guardar(cuenta);
        return new MovimientoDetalle(movimientos.guardar(movimiento), cuenta.getNumeroCuenta());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoDetalle> listar(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            return conNumeroDeCuenta(movimientos.listarTodos());
        }
        Cuenta cuenta = cuentas.buscarPorNumero(numeroCuenta)
                .orElseThrow(() -> new CuentaNoEncontradaException(numeroCuenta));
        return conNumeroDeCuenta(movimientos.listarPorCuenta(cuenta.getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoDetalle buscarPorId(UUID id) {
        return conNumeroDeCuenta(List.of(obtener(id))).get(0);
    }

    @Override
    public MovimientoDetalle actualizarDescripcion(UUID id, String descripcion) {
        Movimiento movimiento = obtener(id);
        movimiento.actualizarDescripcion(descripcion);
        return conNumeroDeCuenta(List.of(movimientos.guardar(movimiento))).get(0);
    }

    private Movimiento obtener(UUID id) {
        return movimientos.buscarPorId(id).orElseThrow(() -> new MovimientoNoEncontradoException(id));
    }

    private List<MovimientoDetalle> conNumeroDeCuenta(List<Movimiento> lista) {
        List<UUID> ids = lista.stream().map(Movimiento::getCuentaId).distinct().toList();
        if (ids.isEmpty()) {
            return List.of();
        }
        Map<UUID, String> numeros = cuentas.buscarPorIds(ids).stream()
                .collect(Collectors.toMap(Cuenta::getId, Cuenta::getNumeroCuenta, (a, b) -> a, java.util.HashMap::new));
        return lista.stream()
                .map(m -> new MovimientoDetalle(m, numeros.get(m.getCuentaId())))
                .toList();
    }
}
