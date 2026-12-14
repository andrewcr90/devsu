package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.command.CrearCuentaCommand;
import com.devsu.banco.cuentas.application.port.in.CuentaUseCase;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CuentaService implements CuentaUseCase {

    @Override
    public Cuenta crear(CrearCuentaCommand comando) {
        return null;
    }

    @Override
    public List<Cuenta> listar() {
        return List.of();
    }

    @Override
    public Cuenta buscarPorNumero(String numeroCuenta) {
        return null;
    }

    @Override
    public Cuenta reemplazar(String numeroCuenta, TipoCuenta tipoCuenta, boolean estado) {
        return null;
    }

    @Override
    public Cuenta actualizarParcialmente(String numeroCuenta, TipoCuenta tipoCuenta, Boolean estado) {
        return null;
    }


}