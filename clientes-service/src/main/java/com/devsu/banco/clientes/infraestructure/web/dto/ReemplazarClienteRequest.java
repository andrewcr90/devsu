package com.devsu.banco.clientes.infraestructure.web.dto;

import com.devsu.banco.clientes.domain.enums.Genero;
import jakarta.validation.constraints.*;

public record ReemplazarClienteRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite máximo 100 caracteres")
        String nombre,

        @NotNull(message = "El género es obligatorio (MASCULINO, FEMENINO u OTRO)")
        Genero genero,

        @Min(value = ReglasValidacion.EDAD_MINIMA, message = "La edad mínima es 18")
        @Max(value = ReglasValidacion.EDAD_MAXIMA, message = "La edad máxima es 120")
        Integer edad,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(max = 200, message = "La dirección admite máximo 200 caracteres")
        String direccion,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = ReglasValidacion.TELEFONO_REGEX, message = ReglasValidacion.TELEFONO_MSG)
        String telefono,

        @NotNull(message = "El estado es obligatorio")
        Boolean estado) {
}

