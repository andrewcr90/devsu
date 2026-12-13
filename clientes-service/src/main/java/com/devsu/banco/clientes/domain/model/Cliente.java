package com.devsu.banco.clientes.domain.model;

import com.devsu.banco.clientes.domain.enums.Genero;
import com.devsu.banco.clientes.domain.validation.Validaciones;
import lombok.Builder;

import java.util.UUID;

@Builder
public class Cliente extends Persona {

    private String contrasenaHash;
    private boolean estado;
    private Cliente(UUID id, String identificacion, String nombre, Genero genero, Integer edad,
                    String direccion, String telefono, String contrasenaHash, boolean estado) {
        super(id, identificacion, nombre, genero, edad, direccion, telefono);
        this.contrasenaHash = Validaciones.textoObligatorio(contrasenaHash, "contrasena");
        this.estado = estado;
    }

    public static Cliente crear(String identificacion, String nombre, Genero genero, Integer edad,
                                String direccion, String telefono, String contrasenaHash, boolean estado) {
        return new Cliente(UUID.randomUUID(), identificacion, nombre, genero, edad,
                direccion, telefono, contrasenaHash, estado);
    }

    public static Cliente reconstruir(UUID id, String identificacion, String nombre, Genero genero,
                                      Integer edad, String direccion, String telefono,
                                      String contrasenaHash, boolean estado) {
        return new Cliente(id, identificacion, nombre, genero, edad, direccion, telefono,
                contrasenaHash, estado);
    }

    public void reemplazarDatos(String nombre, Genero genero, Integer edad, String direccion,
                                String telefono, boolean estado) {
        actualizarDatosPersonales(nombre, genero, edad, direccion, telefono);
        this.estado = estado;
    }

    public void actualizarParcialmente(String nombre, Genero genero, Integer edad, String direccion,
                                       String telefono, Boolean estado) {
        actualizarDatosPersonales(
                nombre != null ? nombre : getNombre(),
                genero != null ? genero : getGenero(),
                edad != null ? edad : getEdad(),
                direccion != null ? direccion : getDireccion(),
                telefono != null ? telefono : getTelefono());
        if (estado != null) {
            this.estado = estado;
        }
    }

    public void cambiarContrasenaHash(String nuevoHash) {
        this.contrasenaHash = Validaciones.textoObligatorio(nuevoHash, "contrasena");
    }

    /*
    * Borrado logico/ no se elimina fisicamente el registro de la BD
    * */
    public void desactivar() {
        this.estado = false;
    }

    public String getContrasenaHash() { return contrasenaHash; }
    public boolean isEstado() { return estado; }
}
