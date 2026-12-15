package com.devsu.banco.cuentas.infraestructure.persistence;


import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.infraestructure.persistence.entity.ClienteRefEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteRefPersistenceMapper {

    public ClienteRef toDomain(ClienteRefEntity e) {
        return new ClienteRef(e.getClienteId(), e.getIdentificacion(), e.getNombre(), e.isEstado());
    }

    public ClienteRefEntity toEntity(ClienteRef c) {
        ClienteRefEntity e = new ClienteRefEntity();
        e.setClienteId(c.clienteId());
        e.setIdentificacion(c.identificacion());
        e.setNombre(c.nombre());
        e.setEstado(c.estado());
        return e;
    }
}
