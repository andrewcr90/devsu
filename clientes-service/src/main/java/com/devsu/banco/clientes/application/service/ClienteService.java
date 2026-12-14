package com.devsu.banco.clientes.application.service;

import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.command.ReemplazarClienteCommand;
import com.devsu.banco.clientes.application.port.in.ClienteUseCase;
import com.devsu.banco.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.banco.clientes.application.port.out.PasswordHasherPort;
import com.devsu.banco.clientes.domain.exception.ClienteDuplicadoException;
import com.devsu.banco.clientes.domain.exception.ClienteNoEncontradoException;
import com.devsu.banco.clientes.domain.model.Cliente;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ClienteService implements ClienteUseCase {

    private final ClienteRepositoryPort clienteRepositorio;
    private final PasswordHasherPort hashContrasena;

    public ClienteService(ClienteRepositoryPort repositorio, PasswordHasherPort hasher
    ) {
        this.clienteRepositorio = repositorio;
        this.hashContrasena = hasher;
    }


    @Override
    public Cliente crear(CrearClienteCommand c) {
        if (clienteRepositorio.existePorIdentificacion(c.identificacion())) {
            throw new ClienteDuplicadoException(c.identificacion());
        }
        Cliente cliente = Cliente.crear(c.identificacion(), c.nombre(), c.genero(), c.edad(),
                c.direccion(), c.telefono(), hashContrasena.hash(c.contrasena()), c.estado());

        return clienteRepositorio.guardar(cliente);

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

    @Override
    public Cliente reemplazar(String identificacion, ReemplazarClienteCommand c) {
        Cliente cliente = obtenerClientePorId(identificacion);
        cliente.reemplazarDatos(c.nombre(), c.genero(), c.edad(), c.direccion(), c.telefono(), c.estado());
        return  clienteRepositorio.guardar(cliente);
    }

    private Cliente obtenerClientePorId(String identificacion) {
        return clienteRepositorio.buscarPorIdentificacion(identificacion)
                .orElseThrow(() -> new ClienteNoEncontradoException(identificacion));
    }
}

