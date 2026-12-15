package com.devsu.banco.clientes.domain.exception;

public class ContrasenaIncorrectaException extends RuntimeException {
    public ContrasenaIncorrectaException() {
        super("La contraseña actual es incorrecta");
    }
}
