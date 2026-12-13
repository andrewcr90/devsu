package com.devsu.banco.clientes.infraestructure.web;

import com.devsu.banco.clientes.application.port.in.ClienteUseCase;
import com.devsu.banco.clientes.domain.model.Cliente;
import com.devsu.banco.clientes.infraestructure.web.dto.ClienteResponse;
import com.devsu.banco.clientes.infraestructure.web.dto.CrearClienteRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteUseCase useCase;

    public ClienteController(ClienteUseCase useCase) {
        this.useCase = useCase;
    }
    @PostMapping
    public ResponseEntity<ClienteResponse> crear(@Valid @RequestBody CrearClienteRequest request) {

        return ResponseEntity.created(URI.create("/api/clientes/" +"123"))
                .body(ClienteResponse.crearCliente(Cliente.builder().build()));
    }


}
