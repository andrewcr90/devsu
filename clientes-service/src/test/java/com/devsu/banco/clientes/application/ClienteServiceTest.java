package com.devsu.banco.clientes.application;

import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort.ClienteEvento;
import com.devsu.banco.clientes.application.port.out.ClienteEventPublisherPort.TipoEvento;
import com.devsu.banco.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.banco.clientes.application.port.out.PasswordHasherPort;
import com.devsu.banco.clientes.application.service.ClienteService;
import com.devsu.banco.clientes.domain.enums.Genero;
import com.devsu.banco.clientes.domain.model.Cliente;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {
    @Mock
    ClienteRepositoryPort repositorio;
    @Mock
    PasswordHasherPort hasher;
    @Mock
    ClienteEventPublisherPort eventos;


    private ClienteService service() {
        return new ClienteService(repositorio, hasher, eventos);
    }

    private CrearClienteCommand comandoCrear() {
        return new CrearClienteCommand("1700000001", "andres ceballos", Genero.MASCULINO, 35,
                "calle centro 213", "098254785", "12345678abc", true);
    }

    @Test
    void crearHasheaLaContrasenaYPublicaEventoCreado() {
        when(repositorio.existePorIdentificacion("1700000001")).thenReturn(false);
        when(hasher.hash("12345678abc")).thenReturn("hash");
        when(repositorio.guardar(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        Cliente creado = service().crear(comandoCrear());

        assertThat(creado.getContrasenaHash()).isEqualTo("hash");
        ArgumentCaptor<ClienteEvento> captor = ArgumentCaptor.forClass(ClienteEvento.class);
        verify(eventos).publicar(captor.capture());
        assertThat(captor.getValue().tipo()).isEqualTo(TipoEvento.CREADO);
        assertThat(captor.getValue().clienteId()).isEqualTo(creado.getId());
    }

}