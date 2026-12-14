package com.devsu.banco.cuentas.domain.exception;

public class ClienteInactivoException extends RuntimeException {
    public ClienteInactivoException(String referencia) {
        super("El cliente " + referencia + " está inactivo");
    }
}
