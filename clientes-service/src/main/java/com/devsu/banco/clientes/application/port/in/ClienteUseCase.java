package com.devsu.banco.clientes.application.port.in;

import com.devsu.banco.clientes.application.command.ActualizarClienteCommand;
import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.command.ReemplazarClienteCommand;
import com.devsu.banco.clientes.domain.model.Cliente;

import java.util.List;

public interface ClienteUseCase {

    Cliente crear(CrearClienteCommand comando);

    List<Cliente> listar();

    Cliente buscarPorIdentificacion(String identificacion);

    void cambiarContrasena(String identificacion, String contrasenaActual, String contrasenaNueva);

    void eliminar(String identificacion);

    Cliente reemplazar(String identificacion, ReemplazarClienteCommand comando);

    Cliente actualizarParcialmente(String identificacion, ActualizarClienteCommand comando);

}
