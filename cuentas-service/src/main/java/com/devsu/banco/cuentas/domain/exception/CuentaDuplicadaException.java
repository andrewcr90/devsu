package com.devsu.banco.cuentas.domain.exception;


public class CuentaDuplicadaException extends RuntimeException {
    public CuentaDuplicadaException(String numero) {
        super("Ya existe una cuenta con número " + numero);
    }
}