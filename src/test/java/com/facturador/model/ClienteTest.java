package com.facturador.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Esta clase lleva adelante todos los test de la clase Cliente y define el
 * comportamiento esperado de la misma.
 * ClienteTest
 */
public class ClienteTest {
        @Test
        @DisplayName("Debe crear un cliente y verificar sus atributos")
        public void testCliente() {
                Cliente cliente = new Cliente("12345678", "Juan", "Pérez", CondicionFiscal.RESPONSABLE_INSCRIPTO,"Calle 123", "555-1234", "juan.perez@example.com");
                assertThat(cliente).isInstanceOf(Cliente.class);
                assertThat(cliente).isNotNull();
                assertThat(cliente.dni()).isEqualTo("12345678");
                assertThat(cliente.nombre()).isEqualTo("Juan");
                assertThat(cliente.apellido()).isEqualTo("Pérez");
                assertThat(cliente.direccion()).isEqualTo("Calle 123");
                assertThat(cliente.telefono()).isEqualTo("555-1234");
                assertThat(cliente.email()).isEqualTo("juan.perez@example.com");
                assertThat(cliente.condicionFiscal()).isEqualTo(CondicionFiscal.RESPONSABLE_INSCRIPTO);
        }

        @Test
        @DisplayName("Debe lanzar IllegalArgumentException al crear un cliente con datos nulos o vacíos")
        public void testClienteDatosInvalidos() {
        // Probar con DNI nulo
        assertThatThrownBy(() -> new Cliente(null, "Juan", "Pérez", CondicionFiscal.RESPONSABLE_INSCRIPTO, "Calle 123", "555-1234", "juan.perez@example.com"))
                .as("Probar con DNI nulo")//mensaje que se muestra si la prueba falla
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El DNI no puede ser nulo o vacío");
        //probar con nombre vacio
        assertThatThrownBy(() -> new Cliente("12345678", "", "Pérez", CondicionFiscal.RESPONSABLE_INSCRIPTO, "Calle 123", "555-1234", "juan.perez@example.com"))
                .as("Probar con nombre vacío")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El nombre no puede ser nulo o vacío");
        //probar con apellido vacio
        assertThatThrownBy(() -> new Cliente("12345678", "Juan", "", CondicionFiscal.RESPONSABLE_INSCRIPTO, "Calle 123", "555-1234", "juan.perez@example.com"))
                .as("Probar con apellido vacío")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El apellido no puede ser nulo o vacío");
        //probar con condicion fiscal nula
        assertThatThrownBy(() -> new Cliente("12345678", "Juan", "Pérez", null, "Calle 123", "555-1234", "juan.perez@example.com"))
                .as("Probar con condición fiscal nula")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("La condición fiscal no puede ser nula");
        //probar con direccion vacia
        assertThatThrownBy(() -> new Cliente("12345678", "Juan", "Pérez", CondicionFiscal.RESPONSABLE_INSCRIPTO, "", "555-1234", "juan.perez@example.com"))
                .as("Probar con dirección vacía")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("La dirección no puede ser nula o vacía");
        //probar con telefono vacio
        assertThatThrownBy(() -> new Cliente("12345678", "Juan", "Pérez", CondicionFiscal.RESPONSABLE_INSCRIPTO, "Calle 123", "", "juan.perez@example.com"))
                .as("Probar con teléfono vacío")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El teléfono no puede ser nulo o vacío");
        }
}
