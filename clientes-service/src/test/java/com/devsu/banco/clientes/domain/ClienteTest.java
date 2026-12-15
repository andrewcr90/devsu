package com.devsu.banco.clientes.domain;
import com.devsu.banco.clientes.domain.enums.Genero;
import com.devsu.banco.clientes.domain.model.Cliente;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
public class ClienteTest {

    private Cliente nuevoCliente() {
        return Cliente.crear("1700000001", "Andres Ceballos", Genero.MASCULINO, 35,
                "Calle 123", "098254785", "hash-bcrypt", true);
    }

    @Test
    @DisplayName("Al crear un cliente se genera su UUID y queda activo")
    void crearGeneraIdYQuedaActivo() {
        Cliente cliente = nuevoCliente();

        assertThat(cliente.getId()).isNotNull();
        assertThat(cliente.isEstado()).isTrue();
        assertThat(cliente.getIdentificacion()).isEqualTo("1700000001");
    }

    @Test
    @DisplayName("La actualizacion completa no modifica identificación ni contraseña")
    void reemplazarDatosConservaIdentificacionYContrasena() {
        Cliente cliente = nuevoCliente();

        cliente.reemplazarDatos("Andres Ceballos", Genero.OTRO, null, "Nueva dirección", "0999999999", false);

        assertThat(cliente.getNombre()).isEqualTo("Andres Ceballos");
        assertThat(cliente.getEdad()).isNull();
        assertThat(cliente.isEstado()).isFalse();
        assertThat(cliente.getIdentificacion()).isEqualTo("1700000001");
        assertThat(cliente.getContrasenaHash()).isEqualTo("hash-bcrypt");
    }

    @Test
    @DisplayName("La actualización parcial solo cambia los campos informados")
    void actualizarParcialmenteConservaCamposNulos() {
        Cliente cliente = nuevoCliente();

        cliente.actualizarParcialmente(null, null, null, null, "0988888888", null);

        assertThat(cliente.getTelefono()).isEqualTo("0988888888");
        assertThat(cliente.getNombre()).isEqualTo("Andres Ceballos");
        assertThat(cliente.getEdad()).isEqualTo(35);
        assertThat(cliente.isEstado()).isTrue();
    }

    @Test
    @DisplayName("Desactivar realiza el borrado lógico")
    void desactivarHaceBorradoLogico() {
        Cliente cliente = nuevoCliente();

        cliente.desactivar();

        assertThat(cliente.isEstado()).isFalse();
    }

    @Test
    @DisplayName("No permite un nombre en blanco")
    void rechazaNombreEnBlanco() {
        assertThatThrownBy(() -> Cliente.crear("1700000001", "  ", Genero.MASCULINO, null,
                "Dir", "0987654321", "hash", true))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("nombre");
    }
}
