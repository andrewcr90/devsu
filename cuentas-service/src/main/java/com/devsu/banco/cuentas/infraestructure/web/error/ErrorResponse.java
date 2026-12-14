package com.devsu.banco.cuentas.infraestructure.web.error;

import java.time.Instant;

public record ErrorResponse(Instant timestamp, int status, String error, String message, String path) {
}

