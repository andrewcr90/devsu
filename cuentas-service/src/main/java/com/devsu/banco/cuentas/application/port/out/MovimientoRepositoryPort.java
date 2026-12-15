package com.devsu.banco.cuentas.application.port.out;

import com.devsu.banco.cuentas.domain.model.Movimiento;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MovimientoRepositoryPort {

    Movimiento guardar(Movimiento movimiento);

    Optional<Movimiento> buscarPorId(UUID id);

    List<Movimiento> listarTodos();

    List<Movimiento> listarPorCuenta(UUID cuentaId);

    /** Movimientos de las cuentas indicadas con desde <= fecha < hasta, ordenados por fecha. */
    List<Movimiento> listarPorCuentasEnRango(Collection<UUID> cuentaIds, LocalDateTime desde, LocalDateTime hasta);
}

