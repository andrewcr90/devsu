package com.devsu.banco.cuentas.application.command;

import java.util.UUID;

public record SincronizarClienteCommand(UUID clienteId, String identificacion, String nombre, boolean estado) {
}
