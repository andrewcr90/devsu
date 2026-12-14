package com.devsu.banco.clientes.infraestructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CambiarContrasenaRequest(
        @NotBlank(message = "La contraseña actual es obligatoria")
        String contrasenaActual,

        @NotBlank(message = "La contraseña nueva es obligatoria")
        @Size(min = 8, max = 72, message = ReglasValidacion.CONTRASENA_LONGITUD_MSG)
        @Pattern(regexp = ReglasValidacion.CONTRASENA_REGEX, message = ReglasValidacion.CONTRASENA_MSG)
        String contrasenaNueva) {
}
