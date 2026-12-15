package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.command.SincronizarClienteCommand;
import com.devsu.banco.cuentas.application.port.in.ClienteSyncUseCase;
import com.devsu.banco.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.banco.cuentas.domain.model.ClienteRef;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClienteSyncService implements ClienteSyncUseCase {

    private final ClienteRefRepositoryPort clientes;

    public ClienteSyncService(ClienteRefRepositoryPort clientes) {
        this.clientes = clientes;
    }

    @Override
    public void sincronizar(SincronizarClienteCommand c) {
        clientes.guardar(new ClienteRef(c.clienteId(), c.identificacion(), c.nombre(), c.estado()));
    }
}