package com.facturador.model;

import java.math.BigDecimal;

import com.facturador.exception.StockInsuficienteException;

public final class ProductoFisico extends Producto {
    private int stock;
    private int stockMinimo;
    private double pesoKg;

    public ProductoFisico(String codigo, String nombre, BigDecimal precio, Categoria categoria, int stock, int stockMinimo, double pesoKg) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        super(codigo, nombre, categoria, precio);
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.pesoKg = pesoKg;
    }

    public int getStock() {
        return stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void descontarStock(int cantidad) {
        if (cantidad > stock) {
            throw new StockInsuficienteException(this.getNombre());
        }
        if (cantidad <= 0 ){
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor a cero.");
        }
        stock -= cantidad;
    }

    public boolean pedirEnvio() {
        return stock < stockMinimo;
    }
    
}
