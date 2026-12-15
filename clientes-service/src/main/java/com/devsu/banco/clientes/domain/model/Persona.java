package com.devsu.banco.clientes.domain.model;

import com.devsu.banco.clientes.domain.enums.Genero;

import java.util.UUID;

import static com.devsu.banco.clientes.domain.validation.Validaciones.obligatorio;
import static com.devsu.banco.clientes.domain.validation.Validaciones.textoObligatorio;

public abstract class Persona {

    private final UUID id;
    private final String identificacion;
    private String nombre;
    private Genero genero;
    private Integer edad;
    private String direccion;
    private String telefono;
    public UUID getId() { return id; }
    public String getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public Genero getGenero() { return genero; }
    public Integer getEdad() { return edad; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    protected Persona(UUID id, String identificacion, String nombre, Genero genero,
                      Integer edad, String direccion, String telefono) {
        this.id = obligatorio(id, "id");
        this.identificacion = textoObligatorio(identificacion, "identificacion");
        asignarDatosPersonales(nombre, genero, edad, direccion, telefono);
    }

    protected void actualizarDatosPersonales(String nombre, Genero genero, Integer edad,
                                             String direccion, String telefono) {
        asignarDatosPersonales(nombre, genero, edad, direccion, telefono);
    }

    private void asignarDatosPersonales(String nombre, Genero genero, Integer edad,
                                        String direccion, String telefono) {
        this.nombre = textoObligatorio(nombre, "nombre");
        this.genero = obligatorio(genero, "genero");
        this.edad = edad;
        this.direccion = textoObligatorio(direccion, "direccion");
        this.telefono = textoObligatorio(telefono, "telefono");
    }



}
