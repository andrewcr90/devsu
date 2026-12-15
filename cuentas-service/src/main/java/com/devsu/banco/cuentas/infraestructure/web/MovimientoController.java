package com.devsu.banco.cuentas.infraestructure.web;


import com.devsu.banco.cuentas.application.command.RegistrarMovimientoCommand;
import com.devsu.banco.cuentas.application.port.in.MovimientoUseCase;
import com.devsu.banco.cuentas.application.result.MovimientoDetalle;
import com.devsu.banco.cuentas.infraestructure.web.dto.ActualizarMovimientoRequest;
import com.devsu.banco.cuentas.infraestructure.web.dto.MovimientoResponse;
import com.devsu.banco.cuentas.infraestructure.web.dto.RegistrarMovimientoRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoUseCase useCase;

    public MovimientoController(MovimientoUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ResponseEntity<MovimientoResponse> registrar(@Valid @RequestBody RegistrarMovimientoRequest request) {
        MovimientoDetalle detalle = useCase.registrar(new RegistrarMovimientoCommand(
                request.numeroCuenta(), request.valor(), request.descripcion()));
        return ResponseEntity.created(URI.create("/api/movimientos/" + detalle.movimiento().getId()))
                .body(MovimientoResponse.desde(detalle));
    }

    @GetMapping
    public List<MovimientoResponse> listar(@RequestParam(required = false) String numeroCuenta) {
        return useCase.listar(numeroCuenta).stream().map(MovimientoResponse::desde).toList();
    }

    @GetMapping("/{id}")
    public MovimientoResponse obtener(@PathVariable UUID id) {
        return MovimientoResponse.desde(useCase.buscarPorId(id));
    }

    @PatchMapping("/{id}")
    public MovimientoResponse actualizarDescripcion(@PathVariable UUID id,
                                                    @Valid @RequestBody ActualizarMovimientoRequest request) {
        return MovimientoResponse.desde(useCase.actualizarDescripcion(id, request.descripcion()));
    }
}
