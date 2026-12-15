package com.devsu.banco.cuentas.application.port.in;

import com.devsu.banco.cuentas.application.command.SincronizarClienteCommand;

public interface ClienteSyncUseCase {
    void sincronizar(SincronizarClienteCommand comando);
}
