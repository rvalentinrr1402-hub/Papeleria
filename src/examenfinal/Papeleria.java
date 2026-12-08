/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfinal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.TreeMap;

import examenfinal.ClasesHijas.Cuaderno;
import examenfinal.ClasesHijas.Lapicero;
import examenfinal.ClasesHijas.Regla;

public class Papeleria {
    public static void main(String[] args) {
        // 1. Collection MAP: Inventario indexado por código de producto y ordenado
        // automaticamente
        TreeMap<String, Producto> inventario = new TreeMap<>();

        // 2. Collection LIST: Registro ordenado de tickets/ventas en su orden de
        // agregacion
        ArrayList<String> historialVentas = new ArrayList<>();

        // 3. Collection SET: Categorías disponibles (evita duplicados automáticamente)
        HashSet<String> categorias = new HashSet<>();

        // Carga inicial de datos (Polimorfismo: guardamos Cuaderno y Lapicero como
        // Producto)
        inventario.put("C02", new Cuaderno("Cuaderno Cosido", 50.5, 150, "C02", 25, "Doble raya"));
        inventario.put("C01", new Cuaderno("Cuaderno Profesional", 45.0, 100, "C01", 10, "Cuadro Chico"));
        inventario.put("C03", new Cuaderno("Cuaderno pasta gruesa", 60.5, 20, "C03", 40, "Raya y Cuadro grande"));
        inventario.put("L01", new Lapicero("Bolígrafo Punta Fina", 12.5, 5, "L01", "Azul"));
        inventario.put("L02", new Lapicero("Bolígrafo 0.7 mm", 12.5, 5, "L02", "Negro"));
        inventario.put("L03", new Lapicero("Bolígrafo Punta Fina", 12.5, 5, "L03", "Rojo"));
        inventario.put("R01", new Regla("Regla", 15.0, 50, "R01", "Metal"));
        inventario.put("R02", new Regla("Escuadra", 25.0, 75, "R02", "Plastico"));
        inventario.put("R03", new Regla("Transportado", 10.0, 10, "R03", "madera"));

        // prueva de creacion
        try {
            // Stock negativo
            inventario.put("P01", new Cuaderno("Prueva", 50.5, -60, "P01", 10, "Raya"));
        } catch (IllegalArgumentException I) {
            System.out.println(I.getMessage());
        }
        try {
            // nombre vacio
            inventario.put("P02", new Cuaderno(" ", 50.5, 60, "P01", 10, "Raya"));
        } catch (IllegalArgumentException I) {
            System.out.println(I.getMessage());
        }

        categorias.add("Escritura");
        categorias.add("Cuadernos");
        categorias.add("Medicion");
        categorias.add("Escritura"); // Ignorado por el Set

        Scanner sc = new Scanner(System.in);
        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n=== PAPELERÍA 'La tarea' ===");
            System.out.println("Categorías: " + categorias);
            System.out.println("1. Ver inventario");
            System.out.println("2. Realizar venta");
            System.out.println("3. Ver producto con descuento");
            System.out.println("4. Ver historial de ventas");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            try {
                // Excepción manejada por Java: InputMismatchException si ingresan letras
                int opcion = sc.nextInt();
                sc.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1: // ver inventario
                        System.out.println("\n--- INVENTARIO ---");
                        if (inventario.isEmpty()) {
                            System.out.println("El inventario esta vacio.");
                        } else {
                            for (Producto p : inventario.values()) {
                                // Polimorfismo al llamar a toString()
                                System.out.println(p);
                            }
                        }
                        break;

                    case 2: // realizar compra
                        System.out.print("Ingresa el código del producto (ej. C01, P01): ");
                        String codigo = sc.nextLine().toUpperCase();

                        if (!inventario.containsKey(codigo)) {
                            // Excepción estándar de Java lanzada manualmente
                            throw new IllegalArgumentException("El código de producto no existe.");
                        }

                        System.out.print("Cantidad a vender: ");
                        int cantidad = sc.nextInt();

                        if (cantidad <= 0) {
                            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
                        }

                        Producto prod = inventario.get(codigo);
                        // Llamada a método con 'throws' (puede lanzar StockInsuficiente)
                        prod.venta(cantidad);

                        double total = prod.getPrecio() * cantidad;
                        String registro = "Venta: " + cantidad + "x " + prod.getNombre() + " = $" + total;
                        historialVentas.add(registro);
                        System.out.println("¡Venta exitosa! " + registro);
                        break;

                    case 3: // ver producot con descuento
                        System.out.print("Ingresa el código del producto para aplicar descuento (ej. C01, P01): ");
                        codigo = sc.nextLine().toUpperCase();
                        Producto itemdescuento = inventario.get(codigo);
                        if (itemdescuento instanceof Descontable) {
                            Descontable itemConDescuento = (Descontable) itemdescuento;
                            System.out.println(itemdescuento.getNombre() + " -> Precio con descuento: $" + itemConDescuento.calcularDescuento(15));
                        }else{
                            System.out.println("El objeto no existe o no se le puede aplicar el descuento");
                        }
                        break;
                    case 4: // historial de ventas
                        System.out.println("\n--- HISTORIAL DE VENTAS ---");
                        if (historialVentas.isEmpty()) {
                            System.out.println("Aún no hay ventas registradas.");
                        } else {
                            historialVentas.forEach(System.out::println);
                        }
                        break;

                    case 5: // salir
                        ejecutando = false;
                        System.out.println("Cerrando sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
                // posibles excepciones
            } catch (InputMismatchException e) {
                System.out.println("Error de entrada: Debes ingresar un número válido.");
                sc.nextLine(); // Limpiar entrada incorrecta para evitar bucle infinito
            } catch (StockInsuficiente e) {
                System.out.println("Error de inventario: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error en los datos: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
        sc.close();
    }
}
