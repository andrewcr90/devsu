package com.devsu.banco.cuentas.infraestructure.web;

import com.devsu.banco.cuentas.application.command.CrearCuentaCommand;
import com.devsu.banco.cuentas.application.port.in.CuentaUseCase;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.web.dto.CrearCuentaRequest;
import com.devsu.banco.cuentas.infraestructure.web.dto.CuentaResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaUseCase useCase;

    public CuentaController(CuentaUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ResponseEntity<CuentaResponse> crear(@Valid @RequestBody CrearCuentaRequest request) {
        Cuenta cuenta = useCase.crear(new CrearCuentaCommand(request.numeroCuenta(), request.tipoCuenta(),
                request.saldoInicial(), request.estado() == null || request.estado(), request.clienteId()));
        return ResponseEntity.created(URI.create("/api/cuentas/" + cuenta.getNumeroCuenta()))
                .body(CuentaResponse.desde(cuenta));
    }
}
