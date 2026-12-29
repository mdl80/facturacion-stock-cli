package com.facturador.model;

public enum CondicionFiscal {
    RESPONSABLE_INSCRIPTO("Responsable Inscripto"),
    MONOTRIBUTO("Monotributo"),
    EXENTO("Exento"),
    NO_RESPONSABLE("No Responsable"),
    CONSUMIDOR_FINAL("Consumidor Final");

    private final String descripcion;

    CondicionFiscal(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
