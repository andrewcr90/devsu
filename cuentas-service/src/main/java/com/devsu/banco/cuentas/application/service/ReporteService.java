package com.devsu.banco.cuentas.application.service;


import com.devsu.banco.cuentas.application.port.in.ReporteUseCase;
import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class ReporteService implements ReporteUseCase {
    @Override
    public EstadoCuentaReporte generarEstadoCuenta(String identificacionCliente, LocalDate desde, LocalDate hasta) {
        return null;
    }
}
