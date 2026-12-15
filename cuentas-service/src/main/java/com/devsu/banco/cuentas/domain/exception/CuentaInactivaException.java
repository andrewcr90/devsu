package com.devsu.banco.cuentas.domain.exception;

public class CuentaInactivaException extends RuntimeException {
    public CuentaInactivaException(String numero) {
        super("La cuenta " + numero + " está inactiva");
    }
}

