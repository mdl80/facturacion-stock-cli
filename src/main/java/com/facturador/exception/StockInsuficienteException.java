package com.facturador.exception;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String nombreProducto) {
        super("No hay suficiente stock disponible para descontar de " + nombreProducto);
    }
    
}
