package com.devsu.banco.cuentas.infraestructure.persistence;


import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.persistence.entity.CuentaEntity;
import org.springframework.stereotype.Component;

@Component
public class CuentaPersistenceMapper {

    public Cuenta toDomain(CuentaEntity e) {
        return Cuenta.reconstruir(e.getId(), e.getNumeroCuenta(), e.getTipoCuenta(), e.getSaldoInicial(),
                e.getSaldoDisponible(), e.isEstado(), e.getClienteId());
    }

    public CuentaEntity toEntity(Cuenta c) {
        CuentaEntity e = new CuentaEntity();
        e.setId(c.getId());
        e.setNumeroCuenta(c.getNumeroCuenta());
        e.setTipoCuenta(c.getTipoCuenta());
        e.setSaldoInicial(c.getSaldoInicial());
        e.setSaldoDisponible(c.getSaldoDisponible());
        e.setEstado(c.isEstado());
        e.setClienteId(c.getClienteId());
        return e;
    }
}
