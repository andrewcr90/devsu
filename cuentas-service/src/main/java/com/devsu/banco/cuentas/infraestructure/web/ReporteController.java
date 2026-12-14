package com.devsu.banco.cuentas.infraestructure.web;

import com.devsu.banco.cuentas.application.port.in.ReporteUseCase;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {
    private final ReporteUseCase useCase;

    public ReporteController(ReporteUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public EstadoCuentaReporte estadoDeCuenta(@RequestParam("fecha") String fecha,
                                              @RequestParam("cliente") String cliente) {


        return null;
    }

}