package com.devsu.banco.cuentas.infraestructure.web.dto;

import jakarta.validation.constraints.Size;

public record ActualizarMovimientoRequest(
        @Size(max = 200, message = "La descripción admite máximo 200 caracteres")
        String descripcion) {
}
