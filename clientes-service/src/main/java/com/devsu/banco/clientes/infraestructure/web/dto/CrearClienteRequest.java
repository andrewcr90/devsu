package com.devsu.banco.clientes.infraestructure.web.dto;

import com.devsu.banco.clientes.domain.enums.Genero;
import jakarta.validation.constraints.*;

public record CrearClienteRequest(
        @NotBlank(message = "La identificación es obligatoria")
        String identificacion,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite máximo 100 caracteres")
        String nombre,

        @NotNull(message = "El género es obligatorio (MASCULINO, FEMENINO u OTRO)")
        Genero genero,

        Integer edad,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(max = 200, message = "La dirección admite máximo 200 caracteres")
        String direccion,

        @NotBlank(message = "El teléfono es obligatorio")
        String telefono,

        @NotBlank(message = "La contraseña es obligatoria")
        String contrasena,

        Boolean estado) {
}
