package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.command.CrearCuentaCommand;
import com.devsu.banco.cuentas.application.port.in.CuentaUseCase;
import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.banco.cuentas.domain.exception.ClienteInactivoException;
import com.devsu.banco.cuentas.domain.exception.ClienteNoEncontradoException;
import com.devsu.banco.cuentas.domain.exception.CuentaDuplicadaException;
import com.devsu.banco.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.persistence.enums.TipoCuenta;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CuentaService implements CuentaUseCase {

    private final CuentaRepositoryPort cuentas;
    private final ClienteRefRepositoryPort clientes;

    public CuentaService(CuentaRepositoryPort cuentas, ClienteRefRepositoryPort clientes) {
        this.cuentas = cuentas;
        this.clientes = clientes;
    }

    @Override
    public Cuenta crear(CrearCuentaCommand c) {
        ClienteRef cliente = clientes.buscarPorId(c.clienteId())
                .orElseThrow(() -> new ClienteNoEncontradoException(c.clienteId().toString()));
        if (!cliente.estado()) {
            throw new ClienteInactivoException(cliente.identificacion());
        }
        if (cuentas.existePorNumero(c.numeroCuenta())) {
            throw new CuentaDuplicadaException(c.numeroCuenta());
        }
        return cuentas.guardar(Cuenta.crear(c.numeroCuenta(), c.tipoCuenta(), c.saldoInicial(),
                c.estado(), c.clienteId()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cuenta> listar() {
        return cuentas.listarTodas();
    }

    @Override
    @Transactional(readOnly = true)
    public Cuenta buscarPorNumero(String numeroCuenta) {
        return obtener(numeroCuenta);
    }

    @Override
    public Cuenta reemplazar(String numeroCuenta, TipoCuenta tipoCuenta, boolean estado) {
        Cuenta cuenta = obtener(numeroCuenta);
        cuenta.reemplazarDatos(tipoCuenta, estado);
        return cuentas.guardar(cuenta);
    }

    @Override
    public Cuenta actualizarParcialmente(String numeroCuenta, TipoCuenta tipoCuenta, Boolean estado) {
        Cuenta cuenta = obtener(numeroCuenta);
        cuenta.actualizarParcialmente(tipoCuenta, estado);
        return cuentas.guardar(cuenta);
    }

    private Cuenta obtener(String numeroCuenta) {
        return cuentas.buscarPorNumero(numeroCuenta)
                .orElseThrow(() -> new CuentaNoEncontradaException(numeroCuenta));
    }


}