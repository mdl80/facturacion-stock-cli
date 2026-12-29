package com.facturador.model;
/**
 * Clase que representa un cliente en el sistema de facturación.
 * Contiene información relevante sobre el cliente, como su DNI, nombre, apellido, 
 * condición fiscal, dirección, teléfono y correo electrónico.
 * Esta clase es inmutable y utiliza un record para definir sus atributos.(a difderencia de Classes, los records son inmutables y no permiten herencia)
 * Cliente
 * @param dni String que representa el Documento Nacional de Identidad del cliente.
 * @param nombre   String que representa el nombre del cliente.
 * @param apellido  String que representa el apellido del cliente.
 * @param condicionFiscal  Enum que representa la condición fiscal del cliente.
 * @param direccion String que representa la dirección del cliente.
 * @param telefono String que representa el número de teléfono del cliente.
 * @param email String que representa el correo electrónico del cliente.
 */
public record Cliente(String dni, String nombre, String apellido, CondicionFiscal condicionFiscal, String direccion, String telefono, String email) {

    //esto se llama constructor compacto, que permite validar los parámetros de entrada antes de asignarlos a los campos del record.
    public Cliente{
        if (dni == null || dni.isBlank() ) {
            throw new IllegalArgumentException("El DNI no puede ser nulo o vacío");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        if (apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("El apellido no puede ser nulo o vacío");
        }
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede ser nula o vacía");
        }
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono no puede ser nulo o vacío");
        }
        if (condicionFiscal == null) {
            throw new IllegalArgumentException("La condición fiscal no puede ser nula");
        }

    }

    //El record genera automáticamente los métodos equals, hashCode y toString, así como los métodos de acceso para cada campo (dni(), nombre(), apellido(), condicionFiscal(), direccion(), telefono(), email()).
    //como si fuera Lombok, pero sin necesidad de anotaciones.
}

