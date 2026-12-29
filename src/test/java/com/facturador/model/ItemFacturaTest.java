package com.facturador.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Clase de prueba para la clase ItemFactura.
 * ItemFacturaTest
 */
class ItemFacturaTest {

    @Test 
    @DisplayName("Esta prueba crea un ItemFactura y verifica que se haya creado correctamente.")
    void testCrearItemFactura() {

        ProductoFisico producto = new ProductoFisico("Teclado k100", "Teclado mecánico", new java.math.BigDecimal("150.00"), Categoria.ELECTRONICA, 10, 2, 0.5);
        ItemFactura item = new ItemFactura(producto, 2);

        //verificar que el item no es nulo
        assertThat(item).isNotNull().as("El item no debe ser nulo.");
        //verificar que item se una instancia de ItemFactura
        assertThat(item).isInstanceOf(ItemFactura.class).as("El item debe ser una instancia de ItemFactura.");
        // Verificar que el producto del item es el mismo que se pasó al constructor,mensaje por si falla la prueba
        assertThat(item.producto()).isEqualTo(producto).as("El producto del item debe ser el mismo que se pasó al constructor.");
        //verificar que el codigo del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getCodigo()).isEqualTo(producto.getCodigo()).as("El código del producto del item debe ser el mismo que se pasó al constructor.");
        //Verificar que el nombre del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getNombre()).isEqualTo(producto.getNombre()).as("El nombre del producto del item debe ser el mismo que se pasó al constructor.");
        //Verificar que el precio del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getPrecio()).isEqualTo(producto.getPrecioUnitario()).as("El precio del producto del item debe ser el mismo que se pasó al constructor.");
        //verificar que la categoria del producto del item es la misma que se pasó al constructor
        assertThat(item.producto().getCategoria()).isEqualTo(producto.getCategoria()).as("La categoría del producto del item debe ser la misma que se pasó al constructor.");
        //Verificar que el stock del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getStock()).isEqualTo(producto.getStock()).as("El stock del producto del item debe ser el mismo que se pasó al constructor.");
        //verificar que el stock minimo del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getStockMinimo()).isEqualTo(producto.getStockMinimo()).as("El stock mínimo del producto del item debe ser el mismo que se pasó al constructor.");
        //verificar que el peso del producto del item es el mismo que se pasó al constructor
        assertThat(item.producto().getPeso()).isEqualTo(producto.getPesoKg()).as("El peso del producto del item debe ser el mismo que se pasó al constructor.");
        // Verificar que la cantidad del item es la misma que se pasó al constructor
        assertThat(item.cantidad()).isEqualTo(2).as("La cantidad del item debe ser la misma que se pasó al constructor.");

    }

    //verificar que la cantidad del item es mayor a cero
    @Test
    @DisplayName("Debe lanzar IllegalArgumentException al crear un ItemFactura con cantidad menor o igual a cero")
    void testCrearItemFacturaCantidadInvalida() {
        ProductoFisico producto = new ProductoFisico("Teclado k100", "Teclado mecánico", new java.math.BigDecimal("150.00"), Categoria.ELECTRONICA, 10, 2, 0.5);
        //verificar que se lanza IllegalArgumentException al crear un ItemFactura con cantidad menor o igual a cero
        assertThatThrownBy(() -> new ItemFactura(producto, 0))
                .as("Debe lanzar IllegalArgumentException al crear un ItemFactura con cantidad menor o igual a cero")
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("La cantidad debe ser mayor a cero");
    }

    //verificar que la cantidad del item no sea mayor al stock del producto
}