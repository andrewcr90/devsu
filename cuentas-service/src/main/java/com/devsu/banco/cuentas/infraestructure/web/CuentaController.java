package com.devsu.banco.cuentas.infraestructure.web;

import com.devsu.banco.cuentas.application.command.CrearCuentaCommand;
import com.devsu.banco.cuentas.application.port.in.CuentaUseCase;
import com.devsu.banco.cuentas.domain.model.Cuenta;
import com.devsu.banco.cuentas.infraestructure.web.dto.ActualizarCuentaRequest;
import com.devsu.banco.cuentas.infraestructure.web.dto.CrearCuentaRequest;
import com.devsu.banco.cuentas.infraestructure.web.dto.CuentaResponse;
import com.devsu.banco.cuentas.infraestructure.web.dto.ReemplazarCuentaRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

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

    @GetMapping
    public List<CuentaResponse> listar() {
        return useCase.listar().stream().map(CuentaResponse::desde).toList();
    }

    @GetMapping("/{numeroCuenta}")
    public CuentaResponse obtener(@PathVariable String numeroCuenta) {
        return CuentaResponse.desde(useCase.buscarPorNumero(numeroCuenta));
    }

    @PutMapping("/{numeroCuenta}")
    public CuentaResponse reemplazar(@PathVariable String numeroCuenta,
                                     @Valid @RequestBody ReemplazarCuentaRequest request) {
        return CuentaResponse.desde(useCase.reemplazar(numeroCuenta, request.tipoCuenta(), request.estado()));
    }

    @PatchMapping("/{numeroCuenta}")
    public CuentaResponse actualizarParcialmente(@PathVariable String numeroCuenta,
                                                 @Valid @RequestBody ActualizarCuentaRequest request) {
        return CuentaResponse.desde(useCase.actualizarParcialmente(numeroCuenta, request.tipoCuenta(),
                request.estado()));
    }
}
