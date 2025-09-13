/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.tienda.express;

import java.util.*;

public class TiendaExpress {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            List<Double> carrito = new ArrayList<>();
            int opcion;
            
            do {
                mostrarMenu();
                opcion = leerOpcion(sc);
                
                switch (opcion) {
                    case 1 -> {
                        // ejemplo con productos fijos
                        System.out.println("Seleccione producto:");
                        System.out.println("1. Manzanas ($1.50)");
                        System.out.println("2. Pan ($2.00)");
                        System.out.println("3. Leche ($3.20)");
                        int prod = leerOpcion(sc);
                        switch (prod) {
                            case 1 -> agregarProducto(carrito, 1.50);
                            case 2 -> agregarProducto(carrito, 2.00);
                            case 3 -> agregarProducto(carrito, 3.20);
                            default -> System.out.println("Producto no válido.");
                        }
                    }
                    case 3 -> {
                        pagar(carrito, sc);
                        carrito.clear(); // limpia carrito tras pagar
                    }
                    case 4 -> System.out.println("Gracias por visitar Tienda Express.");
                    default -> System.out.println("Opción inválida.");
                }
                
            } while (opcion != 4);
        }
    }

    static void mostrarMenu() {
        System.out.println("\n--- TIENDA EXPRESS ---");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida. Ingrese un número: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado. Precio: $" + precio);
    }

    static double total(double base, double imp) {
        return base + (base * imp);
    }

    static void confirmarCompra(String correo, double total) {
        if (correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            System.out.println("\nCompra confirmada para: " + correo);
            System.out.println("Total a pagar: $" + total);
            System.out.println("¡Gracias por su compra!");
        } else {
            System.out.println("Correo inválido. No se pudo confirmar la compra.");
        }
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos primero.");
            return;
        }

        double subtotal = 0;
        for (double precio : carrito) {
            subtotal += precio;
        }
        double totalFinal = total(subtotal, 0.15); // 15% impuesto
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Total (con impuesto): $%.2f%n", totalFinal);

        System.out.print("Ingrese su correo para confirmar compra: ");
        String correo = sc.next();
        confirmarCompra(correo, totalFinal);
    }
}

