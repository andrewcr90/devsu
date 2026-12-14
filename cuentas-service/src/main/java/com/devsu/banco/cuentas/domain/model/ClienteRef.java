package com.devsu.banco.cuentas.domain.model;

import java.util.UUID;

public record ClienteRef(UUID clienteId, String identificacion,
                         String nombre, boolean estado) {
}
