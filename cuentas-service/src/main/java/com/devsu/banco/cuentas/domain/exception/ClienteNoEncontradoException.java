package com.devsu.banco.cuentas.domain.exception;

public class ClienteNoEncontradoException extends RuntimeException {
    public ClienteNoEncontradoException(String referencia) {
        super("No se encontró el cliente " + referencia + " (verifique que exista en clientes-service)");
    }
}