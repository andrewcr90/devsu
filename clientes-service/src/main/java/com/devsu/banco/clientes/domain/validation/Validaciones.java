package com.devsu.banco.clientes.domain.validation;

public class Validaciones {
// **
// Clase usada para realizar validaciones de campos obligatorios
// **//
    private Validaciones() {
    }

    public static <T> T obligatorio(T valor, String campo) {
        if (valor == null) {
            throw campoObligatorio(campo);
        }
        return valor;
    }

    public static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw campoObligatorio(campo);
        }
        return valor.trim();
    }

    private static IllegalArgumentException campoObligatorio(String campo) {
        return new IllegalArgumentException("El campo '" + campo + "' es obligatorio");
    }
}
