package com.facturador.model;

import java.math.BigDecimal;
/**
 * Esta clase representa un producto en el sistema de facturacion y stock. 
 * Es una clase abstracta que define los atributos y comportamientos comunes a todos los productos.
 * Producto
 */

//sealed, sella la clase para que solo las clases especificadas puedan extenderla, en este caso ProductoFisico y ProductoDigital
public sealed abstract class Producto permits ProductoFisico, ProductoDigital {
    private String nombre;
    private String codigo;
    private Categoria categoria;
    private BigDecimal precioUnitario;

    //constructor
    public Producto(String codigo, String nombre, Categoria categoria, BigDecimal precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioUnitario = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }
}
