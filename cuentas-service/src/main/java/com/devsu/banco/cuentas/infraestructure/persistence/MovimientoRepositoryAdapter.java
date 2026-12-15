package com.devsu.banco.cuentas.infraestructure.persistence;

import com.devsu.banco.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.banco.cuentas.domain.model.Movimiento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class MovimientoRepositoryAdapter implements MovimientoRepositoryPort {

    private final MovimientoJpaRepository jpa;
    private final MovimientoPersistenceMapper mapper;

    @Override
    public Movimiento guardar(Movimiento movimiento) {
        return mapper.toDomain(jpa.save(mapper.toEntity(movimiento)));
    }

    @Override
    public Optional<Movimiento> buscarPorId(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Movimiento> listarTodos() {
        return jpa.findAllByOrderByFechaAsc().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Movimiento> listarPorCuenta(UUID cuentaId) {
        return jpa.findByCuentaIdOrderByFechaAsc(cuentaId).stream().map(mapper::toDomain).toList();
    }


    @Override
    public List<Movimiento> listarPorCuentasEnRango(Collection<UUID> cuentaIds, LocalDateTime desde,
                                                    LocalDateTime hasta) {
        return jpa.buscarEnRango(cuentaIds, desde, hasta).stream().map(mapper::toDomain).toList();
    }
}
