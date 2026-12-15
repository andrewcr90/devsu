package com.devsu.banco.cuentas.application.port.in;


import com.devsu.banco.cuentas.application.result.EstadoCuentaReporte;

import java.time.LocalDate;

public interface ReporteUseCase {

    EstadoCuentaReporte generarEstadoCuenta(String identificacionCliente, LocalDate desde, LocalDate hasta);
}
