package com.devsu.banco.clientes.application.port.out;

import com.devsu.banco.clientes.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {

    Cliente guardar(Cliente cliente);

    Optional<Cliente> buscarPorIdentificacion(String identificacion);

    boolean existePorIdentificacion(String identificacion);

    List<Cliente> listarTodos();
}