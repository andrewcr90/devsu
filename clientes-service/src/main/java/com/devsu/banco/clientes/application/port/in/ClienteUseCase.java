package com.devsu.banco.clientes.application.port.in;

import com.devsu.banco.clientes.domain.model.Cliente;

import java.util.List;

public interface ClienteUseCase {

    List<Cliente> listar();

    Cliente buscarPorIdentificacion(String identificacion);

    void cambiarContrasena(String identificacion, String contrasenaActual, String contrasenaNueva);

    void eliminar(String identificacion);
}
