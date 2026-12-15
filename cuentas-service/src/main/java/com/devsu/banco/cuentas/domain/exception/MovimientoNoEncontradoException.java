package com.devsu.banco.cuentas.domain.exception;

import java.util.UUID;

public class MovimientoNoEncontradoException extends RuntimeException {
    public MovimientoNoEncontradoException(UUID id) {
        super("No existe el movimiento " + id);
    }
}
