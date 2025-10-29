package com.company.main.modelo;
import com.company.main.excepciones.InventarioException;
/**
 * Clase que representa un producto alimenticio.
 * Extiende la clase Producto se agrego fecha de caducidad.
 */
public class ProductoAlimenticio  extends Producto{
    private String FechaDeCaducidad;
  /**
     * Constructor de la clase ProductoAlimenticio.
     * @param codigo Código del producto.
     * @param nombre Nombre del producto.
     * @param precio Precio del producto.
     * @param FechaDeCaducidad Fecha de caducidad del producto.
     * @throws InventarioException Si la fecha de caducidad es pasada.
     */
    public ProductoAlimenticio(String codigo, String nombre, double precio, String FechaDeCaducidad ) throws InventarioException{
        super(codigo, nombre, precio);
        this.FechaDeCaducidad=FechaDeCaducidad;
    }
    /**
     * Obtiene la fecha de caducidad.
     *
     * @return la fecha de caducidad.
     */
    public String getFechaDeCaducidad() {
        return FechaDeCaducidad;
    }
     /**
     * Establece la fecha de caducidad. Esta comprobación es una simulación simple:
     * se compara lexicográficamente la fecha con una FECHA_SIMULADA_ACTUAL.
     *
     * @param FechaDeCaducidad fecha en "YYYY-MM-DD".
     * @throws IllegalArgumentException si la fecha es nula o vacía.
     * @throws InventarioException     si la fecha es anterior a la fecha simulada actual.
     */

    public void setFechaDeCaducidad(String FechaDeCaducidad) throws InventarioException {
  if (FechaDeCaducidad == null || FechaDeCaducidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha de caducidad no puede estar vacia.");
        }
        if (FechaDeCaducidad.compareTo("2024-12-20") < 0) {
            throw new InventarioException("El producto esta caducado");
        }
        this.FechaDeCaducidad = FechaDeCaducidad;
    }    
       @Override
    public String toString() {
        return getDetalleBase() + ", Fecha de Caducidad: " + getFechaDeCaducidad() + ", ID Interno: " + generarIDInterno();

    }
}
