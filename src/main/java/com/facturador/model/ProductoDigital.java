package com.facturador.model;

import java.math.BigDecimal;

public final class ProductoDigital extends Producto {
    private String url;
    private String claveLicencia;

    public ProductoDigital(String codigo, String nombre, BigDecimal precio, Categoria categoria, String url, String claveLicencia) {
        super(codigo, nombre, categoria, precio);
        this.url = url;
        this.claveLicencia = claveLicencia;
    }

    public String getUrl() {
        return url;
    }

    public String getClaveLicencia() {
        return claveLicencia;
    }

    public boolean pedirEnvio() {
        // Los productos digitales no requieren envío físico
        return false;
    }
    
}
