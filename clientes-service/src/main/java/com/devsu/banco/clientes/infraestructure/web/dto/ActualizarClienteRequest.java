package com.devsu.banco.clientes.infraestructure.web.dto;

import com.devsu.banco.clientes.domain.enums.Genero;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ActualizarClienteRequest(
        @Size(max = 100, message = "El nombre admite máximo 100 caracteres")
        String nombre,

        Genero genero,

        @Min(value = ReglasValidacion.EDAD_MINIMA, message = "La edad mínima es 18")
        @Max(value = ReglasValidacion.EDAD_MAXIMA, message = "La edad máxima es 120")
        Integer edad,

        @Size(max = 200, message = "La dirección admite máximo 200 caracteres")
        String direccion,

        @Pattern(regexp = ReglasValidacion.TELEFONO_REGEX, message = ReglasValidacion.TELEFONO_MSG)
        String telefono,

        Boolean estado) {
}
