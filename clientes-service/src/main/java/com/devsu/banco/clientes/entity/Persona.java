package com.devsu.banco.clientes.entity;

import com.devsu.banco.clientes.entity.enums.Genero;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(
            name = "personas",
            indexes = {
                    @Index(name = "idx_persona_identificacion", columnList = "identificacion")
            }
    )
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Inheritance(strategy = InheritanceType.JOINED)
    public class Persona {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        @Column(nullable = false, length = 100)
        private String nombre;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false, length = 20)
        private Genero genero;

        @Column(nullable = false)
        private Integer edad;

        @Column(nullable = false, unique = true, length = 30)
        private String identificacion;

        @Column(nullable = false, length = 200)
        private String direccion;

        @Column(nullable = false, length = 20)
        private String telefono;
}

