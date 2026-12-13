package com.devsu.banco.clientes.application.service;

import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.port.in.ClienteUseCase;
import com.devsu.banco.clientes.domain.model.Cliente;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteService implements ClienteUseCase {

    @Override
    public Cliente crear(CrearClienteCommand comando) {
        return null;
    }

    @Override
    public List<Cliente> listar() {
        return List.of();
    }

    @Override
    public Cliente buscarPorIdentificacion(String identificacion) {
        return null;
    }

    @Override
    public void cambiarContrasena(String identificacion, String contrasenaActual, String contrasenaNueva) {

    }

    @Override
    public void eliminar(String identificacion) {

    }
}

