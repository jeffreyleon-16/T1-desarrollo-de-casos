/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package caso3;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author DEYVI
 */
public class Caso3 {

    // Colección para almacenar múltiples productos (inventario)
    private final List<Producto> productos;
    // Colección para almacenar las ventas realizadas
    private List<Venta> ventas;

    public Caso3() {
        productos = new ArrayList<>();
        ventas = new ArrayList<>();
    }

    // Agrega un producto al inventario
    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    // Busca un producto por nombre (simple)
    private Producto buscarProductoPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null; // si no lo encuentra
    }

    // Realiza una compra: disminuye stock, crea una venta y maneja errores
    public void realizarCompra(String nombreProducto, int cantidad) {
        try {
            Producto p = buscarProductoPorNombre(nombreProducto);

            if (p == null) {
                System.out.println("Producto no encontrado: " + nombreProducto);
                return;
            }

            // Intentamos disminuir el stock (puede lanzar StockInsuficienteException)
            p.disminuirStock(cantidad);

            // Si todo va bien, registramos la venta
            Venta v = new Venta(p, cantidad);
            ventas.add(v);
            System.out.println("Compra realizada: " + v);

        } catch (StockInsuficienteException e) {
            // Manejo de stock insuficiente
            System.out.println("Error en la compra: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            // Manejo de cantidades inválidas
            System.out.println("Cantidad inválida: " + e.getMessage());
        } catch (Exception e) {
            // Cualquier otro error inesperado
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }

    // Muestra el inventario actual
    public void mostrarProductos() {
        System.out.println("\n=== INVENTARIO ===");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    // Muestra todas las ventas realizadas
    public void mostrarVentas() {
        System.out.println("\n=== VENTAS REALIZADAS ===");
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
        } else {
            for (Venta v : ventas) {
                System.out.println(v);
            }
        }
    }
    
    public static void main(String[] args) {
        
        Caso3 sistema = new Caso3();

        // Cargamos algunos productos de ejemplo
        sistema.agregarProducto(new Producto("Laptop", 2500.0, 5));
        sistema.agregarProducto(new Producto("Mouse", 50.0, 20));
        sistema.agregarProducto(new Producto("Teclado", 80.0, 10));

        Scanner sc = new Scanner(System.in);
        int opcion = -1;   // 🔹 INICIALIZADA

        do {
            System.out.println("\n===== MENÚ SISTEMA DE VENTAS =====");
            System.out.println("1. Ver productos");
            System.out.println("2. Realizar compra");
            System.out.println("3. Ver ventas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            // Manejo básico por si el usuario escribe letras
            if (!sc.hasNextInt()) {
                System.out.println("Ingresa solo números.");
                sc.next(); // limpia el buffer
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1:
                    sistema.mostrarProductos();
                    break;
                case 2:
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();

                    System.out.print("Cantidad a comprar: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Debes ingresar un número entero.");
                        sc.next(); // limpiar
                        break;
                    }
                    int cantidad = sc.nextInt();
                    sc.nextLine();

                    sistema.realizarCompra(nombre, cantidad);
                    break;
                case 3:
                    sistema.mostrarVentas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
    
}
