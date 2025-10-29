package com.company.main;
import com.company.main.excepciones.InventarioException;
import com.company.main.modelo.ProductoAlimenticio;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
            System.out.println("=== GESTIÓN DE INVENTARIO ===");

        boolean correcto = false;

        while (!correcto) {
            try {
                System.out.print("Código del producto: ");
                String codigo = scanner.nextLine();
                System.out.print("Nombre del producto: ");
                String nombre = scanner.nextLine();
                System.out.print("Precio: ");
                double precio = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Fecha de caducidad (YYYY-MM-DD): ");
                String fecha = scanner.nextLine();
                ProductoAlimenticio p = new ProductoAlimenticio(codigo, nombre, precio, fecha);
                System.out.println("\nProducto creado correctamente:");
                System.out.println(p.toString());
                correcto = true;
            } catch (InventarioException e) {
                System.out.println("ERROR de negocio: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR de validación: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Debe ingresar solo números para el precio.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("ERROR desconocido: " + e.getMessage());
            }
        }

        scanner.close();
    }
    }