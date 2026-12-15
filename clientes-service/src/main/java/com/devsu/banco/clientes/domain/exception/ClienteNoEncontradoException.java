package com.devsu.banco.clientes.domain.exception;

public class ClienteNoEncontradoException  extends RuntimeException {
    public ClienteNoEncontradoException(String identificacion) {
        super("No existe un cliente con identificación " + identificacion);
    }
}
