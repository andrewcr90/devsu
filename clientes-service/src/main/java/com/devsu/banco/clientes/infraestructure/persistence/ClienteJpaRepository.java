package com.devsu.banco.clientes.infraestructure.persistence;

import com.devsu.banco.clientes.infraestructure.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, UUID> {

    Optional<ClienteEntity> findByIdentificacion(String identificacion);

    boolean existsByIdentificacion(String identificacion);
}
