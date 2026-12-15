package com.devsu.banco.clientes.infraestructure.web.dto;

import com.devsu.banco.clientes.domain.enums.Genero;
import com.devsu.banco.clientes.domain.model.Cliente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Builder
public record ClienteResponse(UUID clienteId, String identificacion, String nombre, Genero genero,
                              Integer edad, String direccion, String telefono, boolean estado) {

    public static ClienteResponse crearCliente(Cliente c) {
        return new ClienteResponse(c.getId(), c.getIdentificacion(), c.getNombre(), c.getGenero(),
                c.getEdad(), c.getDireccion(), c.getTelefono(), c.isEstado());
    }
}
