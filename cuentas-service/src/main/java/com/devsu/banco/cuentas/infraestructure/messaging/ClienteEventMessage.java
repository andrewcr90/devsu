package com.devsu.banco.cuentas.infraestructure.messaging;

import java.util.UUID;

public record ClienteEventMessage(String tipo, UUID clienteId, String identificacion, String nombre, boolean estado) {
}

