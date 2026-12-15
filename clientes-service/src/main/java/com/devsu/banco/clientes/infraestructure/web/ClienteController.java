package com.devsu.banco.clientes.infraestructure.web;

import com.devsu.banco.clientes.application.command.ActualizarClienteCommand;
import com.devsu.banco.clientes.application.command.CrearClienteCommand;
import com.devsu.banco.clientes.application.command.ReemplazarClienteCommand;
import com.devsu.banco.clientes.application.port.in.ClienteUseCase;
import com.devsu.banco.clientes.domain.model.Cliente;
import com.devsu.banco.clientes.infraestructure.web.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteUseCase useCase;

    public ClienteController(ClienteUseCase useCase) {
        this.useCase = useCase;
    }
    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(@Valid @RequestBody CrearClienteRequest request) {

        Cliente cliente = useCase.crear(
                new CrearClienteCommand(
                request.identificacion(), request.nombre(), request.genero(), request.edad(),
                request.direccion(), request.telefono(), request.contrasena(),
                request.estado() == null || request.estado()));
        return ResponseEntity.created(URI.create("/api/clientes/" + cliente.getIdentificacion()))
                .body(ClienteResponse.crearCliente(cliente));
    }

    @GetMapping
    public List<ClienteResponse> listar() {
        return useCase.listar().stream().map(ClienteResponse::crearCliente).toList();
    }

    @GetMapping("/{identificacion}")
    public ClienteResponse obtenerPorId(@PathVariable String identificacion) {
        return ClienteResponse.crearCliente(useCase.buscarPorIdentificacion(identificacion));
    }

    @PutMapping("/{identificacion}")
    public ClienteResponse actualizar(@PathVariable String identificacion,
                                      @Valid @RequestBody ReemplazarClienteRequest request) {
        return ClienteResponse.crearCliente(useCase.reemplazar(identificacion, new ReemplazarClienteCommand(
                request.nombre(), request.genero(), request.edad(), request.direccion(),
                request.telefono(), request.estado())));
    }

    @PatchMapping("/{identificacion}")
    public ClienteResponse actualizarParcialmente(@PathVariable String identificacion,
                                                  @Valid @RequestBody ActualizarClienteRequest request) {
        return ClienteResponse.crearCliente(useCase.actualizarParcialmente(identificacion,
                new ActualizarClienteCommand(request.nombre(), request.genero(), request.edad(),
                        request.direccion(), request.telefono(), request.estado())));
    }

    @PatchMapping("/{identificacion}/contrasena")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cambiarContrasena(@PathVariable String identificacion,
                                  @Valid @RequestBody CambiarContrasenaRequest request) {
        useCase.cambiarContrasena(identificacion, request.contrasenaActual(), request.contrasenaNueva());
    }

    @DeleteMapping("/{identificacion}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String identificacion) {
        useCase.eliminar(identificacion);
    }

}
