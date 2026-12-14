package com.devsu.banco.cuentas.infraestructure.persistence;


import com.devsu.banco.cuentas.infraestructure.persistence.entity.MovimientosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface MovimientoJpaRepository extends JpaRepository<MovimientosEntity, UUID> {

    List<MovimientosEntity> findAllByOrderByFechaAsc();

    List<MovimientosEntity> findByCuentaIdOrderByFechaAsc(UUID cuentaId);

    @Query("""
            select m from MovimientosEntity m
            where m.cuentaId in :cuentaIds and m.fecha >= :desde and m.fecha < :hasta
            order by m.fecha asc
            """)
    List<MovimientosEntity> buscarEnRango(@Param("cuentaIds") Collection<UUID> cuentaIds,
                                            @Param("desde") LocalDateTime desde,
                                            @Param("hasta") LocalDateTime hasta);
}
