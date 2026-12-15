package com.devsu.banco.clientes.application.command;

import com.devsu.banco.clientes.domain.enums.Genero;

public record ReemplazarClienteCommand(String nombre, Genero genero, Integer edad, String direccion,
                                       String telefono, boolean estado) {
}
