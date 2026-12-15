package com.devsu.banco.clientes.infraestructure.persistence;

import com.devsu.banco.clientes.domain.model.Cliente;
import com.devsu.banco.clientes.infraestructure.persistence.entity.ClienteEntity;
import org.springframework.stereotype.Component;

@Component
public class ClientePersistenceMapper {

    public Cliente toDomain(ClienteEntity e) {
        return Cliente.reconstruir(e.getId(), e.getIdentificacion(), e.getNombre(), e.getGenero(),
                e.getEdad(), e.getDireccion(), e.getTelefono(), e.getContrasena(), e.isEstado());
    }

    public ClienteEntity toEntity(Cliente c) {
        ClienteEntity e = new ClienteEntity();
        e.setId(c.getId());
        e.setIdentificacion(c.getIdentificacion());
        e.setNombre(c.getNombre());
        e.setGenero(c.getGenero());
        e.setEdad(c.getEdad());
        e.setDireccion(c.getDireccion());
        e.setTelefono(c.getTelefono());
        e.setContrasena(c.getContrasenaHash());
        e.setEstado(c.isEstado());
        return e;
    }
}