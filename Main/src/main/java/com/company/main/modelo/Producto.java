
package com.company.main.modelo;
/**
 * Clase abstracta que representa un producto genérico en el sistema de inventario.
 */
public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private static int contadorProductos=0;
    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        contadorProductos ++;
    }
    
      public static int getContadorProductos() {
        return contadorProductos;
    }
    public String getCodigo() {
        return codigo;
    }
/**
     * Obtiene el código del producto.
     * 
     * @param codigo
     */
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre== null || nombre.trim().isEmpty()) {
        throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
     if (precio <= 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }    

  
    
        
    /**
     * Método protegido que genera la información base del producto.
     * Solo visible para las clases hijas.
     * 
     * @return cadena con los detalles base del producto
     */
protected String getDetalleBase() {
        return "Código: " + getCodigo() + ", Nombre: " + getNombre() + ", Precio: " + getPrecio();
    }
 /**
     * Genera un ID interno único para el producto.
     * Método protegido solo para uso de las clases hijas.
     * 
     * @return el ID interno generado
     */
  protected String generarIDInterno() {
        return "IDINT-" + getCodigo() + "-" + contadorProductos;
    }
       @Override
    public String toString() {
        return getDetalleBase();
    }
}
