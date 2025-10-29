package com.company.main.excepciones;

/**
 * Excepción personalizada para errores de inventario.
 */
public class InventarioException extends Exception {
    /**
     * Constructor de la excepción.
     * @param mensaje Mensaje de error.
     */
    public InventarioException(String mensaje) {
        super(mensaje);
    }
}
