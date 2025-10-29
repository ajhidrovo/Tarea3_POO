
package com.company.main.modelo;

public class ProductoElectronico extends Producto {
 /**
     * Constructor de la clase ProductoElectronico.
     * @param codigo Código del producto.
     * @param nombre Nombre del producto.
     * @param precio Precio del producto.
     * @param mesesGarantia Meses de garantía del producto.
     */
    private int MesesDeGarantia;

    public ProductoElectronico(String codigo, String nombre, double precio, int MesesDeGarantia) {
        super(codigo, nombre, precio);
    }
    public int getMesesDeGarantia() {
        return MesesDeGarantia;
    }
  /**
     * Establece los meses de garantía del producto.
     * @param MesesDeGarantia Meses de garantía.
     * @throws IllegalArgumentException Si los meses son negativos.
     */
    public void setMesesDeGarantia(int MesesDeGarantia) {
      if (MesesDeGarantia < 0) {
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        }
        this.MesesDeGarantia = MesesDeGarantia;   
}
     @Override
    public String toString() {
        return getDetalleBase() + ", Meses de Garantía: " + getMesesDeGarantia() +                 ", ID Interno: " + generarIDInterno();

    }
}
