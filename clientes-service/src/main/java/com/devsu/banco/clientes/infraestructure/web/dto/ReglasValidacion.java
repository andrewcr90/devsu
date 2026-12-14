package com.devsu.banco.clientes.infraestructure.web.dto;

public final class ReglasValidacion {

    public static final String IDENTIFICACION_REGEX = "\\d{1,13}";
    public static final String IDENTIFICACION_MSG = "La identificación debe contener solo dígitos (máximo 13)";

    public static final String TELEFONO_REGEX = "\\d{7,10}";
    public static final String TELEFONO_MSG = "El teléfono debe contener solo dígitos (entre 7 y 10)";

    public static final String CONTRASENA_REGEX = ".*[^A-Za-z0-9].*";
    public static final String CONTRASENA_MSG = "La contraseña debe incluir al menos un carácter especial";
    public static final String CONTRASENA_LONGITUD_MSG = "La contraseña debe tener entre 8 y 72 caracteres";

    public static final int EDAD_MINIMA = 18;
    public static final int EDAD_MAXIMA = 120;

    private ReglasValidacion() {
    }
}
