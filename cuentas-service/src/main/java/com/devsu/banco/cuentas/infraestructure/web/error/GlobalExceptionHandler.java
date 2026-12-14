package com.devsu.banco.cuentas.infraestructure.web.error;


import com.devsu.banco.cuentas.domain.exception.ClienteInactivoException;
import com.devsu.banco.cuentas.domain.exception.ClienteNoEncontradoException;
import com.devsu.banco.cuentas.domain.exception.CuentaDuplicadaException;
import com.devsu.banco.cuentas.domain.exception.CuentaNoEncontradaException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.stream.Collectors;


@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler({CuentaNoEncontradaException.class, ClienteNoEncontradoException.class,
//            MovimientoNoEncontradoException.class})
//    public ResponseEntity<ErrorResponse> noEncontrado(RuntimeException ex, HttpServletRequest req) {
//        return responder(HttpStatus.NOT_FOUND, ex.getMessage(), req);
//    }

    @ExceptionHandler({CuentaDuplicadaException.class, DataIntegrityViolationException.class})
    public ResponseEntity<ErrorResponse> conflicto(Exception ex, HttpServletRequest req) {
        String mensaje = ex instanceof CuentaDuplicadaException
                ? ex.getMessage()
                : "La operación viola una restricción de datos (posible número de cuenta duplicado)";
        return responder(HttpStatus.CONFLICT, mensaje, req);
    }

//    @ExceptionHandler({SaldoNoDisponibleException.class, CuentaInactivaException.class,
//            ClienteInactivoException.class})
//    public ResponseEntity<ErrorResponse> reglaDeNegocio(RuntimeException ex, HttpServletRequest req) {
//        return responder(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage(), req);
//    }

    @ExceptionHandler({IllegalArgumentException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponse> solicitudInvalida(Exception ex, HttpServletRequest req) {
        return responder(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> parametroFaltante(MissingServletRequestParameterException ex,
                                                           HttpServletRequest req) {
        return responder(HttpStatus.BAD_REQUEST, "Falta el parámetro obligatorio '" + ex.getParameterName() + "'", req);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> validacion(MethodArgumentNotValidException ex, HttpServletRequest req) {
        String detalle = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .sorted()
                .collect(Collectors.joining("; "));
        return responder(HttpStatus.BAD_REQUEST, detalle, req);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> cuerpoIlegible(HttpMessageNotReadableException ex, HttpServletRequest req) {
        return responder(HttpStatus.BAD_REQUEST,
                "Cuerpo de la solicitud inválido o con valores no permitidos", req);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> inesperado(Exception ex, HttpServletRequest req) {
        if (ex instanceof org.springframework.web.ErrorResponse spring) {
            HttpStatus status = HttpStatus.valueOf(spring.getStatusCode().value());
            return responder(status, status.getReasonPhrase(), req);
        }
        log.error("Error inesperado en {}", req.getRequestURI(), ex);
        return responder(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor", req);
    }

    private ResponseEntity<ErrorResponse> responder(HttpStatus status, String mensaje, HttpServletRequest req) {
        ErrorResponse cuerpo = new ErrorResponse(Instant.now(), status.value(), status.getReasonPhrase(),
                mensaje, req.getRequestURI());
        return ResponseEntity.status(status).body(cuerpo);
    }
}
