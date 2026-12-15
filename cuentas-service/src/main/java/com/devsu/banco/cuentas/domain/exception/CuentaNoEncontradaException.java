package com.devsu.banco.cuentas.domain.exception;

public class CuentaNoEncontradaException extends RuntimeException {
    public CuentaNoEncontradaException(String numero) {
        super("No existe la cuenta " + numero);
    }
}