package com.devsu.banco.cuentas.infraestructure.persistence;


import com.devsu.banco.cuentas.infraestructure.persistence.entity.CuentaEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CuentaJpaRepository extends JpaRepository<CuentaEntity, UUID> {

    boolean existsByNumeroCuenta(String numeroCuenta);
}
