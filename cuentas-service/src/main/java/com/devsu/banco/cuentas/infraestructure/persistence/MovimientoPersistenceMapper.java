package com.devsu.banco.cuentas.infraestructure.persistence;

import com.devsu.banco.cuentas.domain.model.Movimiento;
import com.devsu.banco.cuentas.infraestructure.persistence.entity.MovimientosEntity;
import org.springframework.stereotype.Component;

@Component
public class MovimientoPersistenceMapper {

    public Movimiento toDomain(MovimientosEntity e) {
        return Movimiento.reconstruir(e.getId(), e.getCuentaId(), e.getFecha(), e.getTipoMovimiento(),
                e.getValor(), e.getSaldo(), e.getDescripcion());
    }

    public MovimientosEntity toEntity(Movimiento m) {
        MovimientosEntity e = new MovimientosEntity();
        e.setId(m.getId());
        e.setCuentaId(m.getCuentaId());
        e.setFecha(m.getFecha());
        e.setTipoMovimiento(m.getTipoMovimiento());
        e.setValor(m.getValor());
        e.setSaldo(m.getSaldo());
        e.setDescripcion(m.getDescripcion());
        return e;
    }
}
