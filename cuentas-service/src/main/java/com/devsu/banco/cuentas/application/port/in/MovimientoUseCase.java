package com.devsu.banco.cuentas.application.port.in;

import com.devsu.banco.cuentas.application.command.RegistrarMovimientoCommand;
import com.devsu.banco.cuentas.application.result.MovimientoDetalle;

import java.util.List;
import java.util.UUID;

public interface MovimientoUseCase {

    MovimientoDetalle registrar(RegistrarMovimientoCommand comando);

    List<MovimientoDetalle> listar(String numeroCuenta);

    MovimientoDetalle buscarPorId(UUID id);

    MovimientoDetalle actualizarDescripcion(UUID id, String descripcion);
}
