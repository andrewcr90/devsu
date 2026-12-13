package com.devsu.banco.clientes.application.command;

import com.devsu.banco.clientes.domain.enums.Genero;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Builder
public record CrearClienteCommand(String identificacion, String nombre, Genero genero, Integer edad,
                                  String direccion, String telefono, String contrasena, boolean estado) {
}
