package com.devsu.banco.cuentas.infraestructure.persistence;

import com.devsu.banco.cuentas.infraestructure.persistence.entity.ClienteRefEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClienteRefJpaRepository extends JpaRepository<ClienteRefEntity, UUID> {

    Optional<ClienteRefEntity> findByIdentificacion(String identificacion);
}
