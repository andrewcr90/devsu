package com.devsu.banco.clientes.infraestructure.persistence;

import com.devsu.banco.clientes.domain.enums.EstadoCliente;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@PrimaryKeyJoinColumn(name = "cliente_id")
public class ClienteEntity extends PersonaEntity {

    @Column(name = "contrasena", nullable = false, length = 100)
    private String contrasena;

    @Column(name = "estado", nullable = false)
    private boolean estado;
}
