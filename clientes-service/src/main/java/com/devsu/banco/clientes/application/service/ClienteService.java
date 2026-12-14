package com.devsu.banco.clientes.application.service;

import com.devsu.banco.clientes.application.command.ActualizarClienteCommand;
import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.command.ReemplazarClienteCommand;
import com.devsu.banco.clientes.application.port.in.ClienteUseCase;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.banco.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.banco.clientes.application.port.out.PasswordHasherPort;
import com.devsu.banco.clientes.domain.exception.ClienteDuplicadoException;
import com.devsu.banco.clientes.domain.exception.ClienteNoEncontradoException;
import com.devsu.banco.clientes.domain.exception.ContrasenaIncorrectaException;
import com.devsu.banco.clientes.domain.model.Cliente;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort.ClienteEvento;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort.TipoEvento;
import java.util.List;

@Service
@Transactional
public class ClienteService implements ClienteUseCase {

    private final ClienteRepositoryPort clienteRepositorio;
    private final PasswordHasherPort hashContrasena;
    private final ClienteEventPublisherPort eventos;

    public ClienteService(ClienteRepositoryPort repositorio, PasswordHasherPort hasher,
                          ClienteEventPublisherPort eventos) {
        this.clienteRepositorio = repositorio;
        this.hashContrasena = hasher;
        this.eventos = eventos;
    }


    @Override
    public Cliente crear(CrearClienteCommand c) {
        if (clienteRepositorio.existePorIdentificacion(c.identificacion())) {
            throw new ClienteDuplicadoException(c.identificacion());
        }
        Cliente cliente = Cliente.crear(c.identificacion(), c.nombre(), c.genero(), c.edad(),
                c.direccion(), c.telefono(), hashContrasena.hash(c.contrasena()), c.estado());
        Cliente clienteGuardado =  clienteRepositorio.guardar(cliente);
        publicar(TipoEvento.CREADO, clienteGuardado);
        return clienteGuardado;
    }


    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return clienteRepositorio.listarTodos();
    }

    @Override
    public Cliente buscarPorIdentificacion(String identificacion) {
        return obtenerClientePorId(identificacion);
    }

    @Override
    public void cambiarContrasena(String identificacion, String contrasenaActual, String contrasenaNueva) {
        Cliente cliente = obtenerClientePorId(identificacion);
        if (!hashContrasena.coincide(contrasenaActual, cliente.getContrasenaHash())) {
            throw new ContrasenaIncorrectaException();
        }
        cliente.cambiarContrasenaHash(hashContrasena.hash(contrasenaNueva));
        clienteRepositorio.guardar(cliente);
    }

    @Override
    public void eliminar(String identificacion) {
        Cliente cliente = obtenerClientePorId(identificacion);
        cliente.desactivar();
        Cliente clienteGuardado = clienteRepositorio.guardar(cliente);
        publicar(TipoEvento.ELIMINADO, clienteGuardado);
    }

    @Override
    public Cliente reemplazar(String identificacion, ReemplazarClienteCommand c) {
        Cliente cliente = obtenerClientePorId(identificacion);
        cliente.reemplazarDatos(c.nombre(), c.genero(), c.edad(), c.direccion(), c.telefono(), c.estado());
        Cliente clienteGuardado =   clienteRepositorio.guardar(cliente);
        publicar(TipoEvento.ACTUALIZADO, clienteGuardado);
        return  clienteGuardado;
    }

    @Override
    public Cliente actualizarParcialmente(String identificacion, ActualizarClienteCommand c) {
        Cliente cliente = obtenerClientePorId(identificacion);
        cliente.actualizarParcialmente(c.nombre(), c.genero(), c.edad(), c.direccion(), c.telefono(), c.estado());
        Cliente clienteGuardado = clienteRepositorio.guardar(cliente);
        publicar(TipoEvento.ACTUALIZADO, clienteGuardado);
        return clienteGuardado;
    }

    private Cliente obtenerClientePorId(String identificacion) {
        return clienteRepositorio.buscarPorIdentificacion(identificacion)
                .orElseThrow(() -> new ClienteNoEncontradoException(identificacion));
    }

    private void publicar(TipoEvento tipo, Cliente c) {
        eventos.publicar(new ClienteEvento(tipo, c.getId(), c.getIdentificacion(), c.getNombre(), c.isEstado()));
    }
}

