package com.devsu.banco.cuentas.infraestructure.web;

import com.devsu.banco.cuentas.application.port.in.ReporteUseCase;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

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
        String[] rango = fecha.split(",");
        if (rango.length != 2) {
            throw new IllegalArgumentException("El parámetro 'fecha' debe tener el formato yyyy-MM-dd,yyyy-MM-dd");
        }
        try {
            return useCase.generarEstadoCuenta(cliente.trim(), LocalDate.parse(rango[0].trim()),
                    LocalDate.parse(rango[1].trim()));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Fecha inválida: use el formato yyyy-MM-dd");
        }
    }

}