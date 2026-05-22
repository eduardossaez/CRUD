package CRUD;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class MiAlmacenHashMap {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Producto> productos = new HashMap<>();

    public static void main(String[] args) {

        int opcion;

        do {

            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    nuevoProducto();
                    break;

                case 2:
                    consultarProducto();
                    break;

                case 3:
                    borrarProducto();
                    break;

                case 4:
                    modificarPrecio();
                    break;

                case 5:
                    compraProductos();
                    break;

                case 6:
                    ventaProductos();
                    break;

                case 7:
                    listadoCompleto();
                    break;

                case 8:
                    listadoStockMinimo();
                    break;

                case 9:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 9);
    }

    public static void mostrarMenu() {

        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Nuevo producto");
        System.out.println("2. Consulta producto");
        System.out.println("3. Borrar producto");
        System.out.println("4. Modificar precio");
        System.out.println("5. Compra de productos");
        System.out.println("6. Venta de productos");
        System.out.println("7. Listado completo");
        System.out.println("8. Productos con stock inferior al mínimo");
        System.out.println("9. Terminar");
    }

    public static int leerOpcion() {

        try {
            System.out.print("Opción: ");
            return sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Debe introducir un número.");
            sc.nextLine();
            return -1;
        }
    }

    public static void nuevoProducto() {

        try {

            System.out.print("Código: ");
            int codigo = sc.nextInt();
            sc.nextLine();

            if (productos.containsKey(codigo)) {
                System.out.println("Código duplicado.");
                return;
            }

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Stock: ");
            int stock = sc.nextInt();

            System.out.print("Stock mínimo: ");
            int stockMin = sc.nextInt();

            float precio = leerPrecio();

            Producto p = new Producto(codigo, nombre, stock, stockMin, precio);

            productos.put(codigo, p);

            System.out.println("Producto insertado.");

        } catch (InputMismatchException e) {
            System.out.println("Error de formato.");
            sc.nextLine();
        }
    }

    public static Producto buscarProducto(int codigo) {
        return productos.get(codigo);
    }

    public static void consultarProducto() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        Producto p = buscarProducto(codigo);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    public static void borrarProducto() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        Producto p = buscarProducto(codigo);

        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println(p);

        System.out.print("Confirmar borrado (s/n): ");
        sc.nextLine();
        String r = sc.nextLine();

        if (r.equalsIgnoreCase("s")) {
            productos.remove(codigo);
            System.out.println("Producto eliminado.");
        }
    }

    public static void modificarPrecio() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        Producto p = buscarProducto(codigo);

        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println(p);

        float precio = leerPrecio();

        p.setPrecio(precio);

        System.out.println("Precio actualizado.");
    }

    public static float leerPrecio() {

        float precio;

        do {

            System.out.print("Precio: ");
            precio = sc.nextFloat();

            if (precio <= 0) {
                System.out.println("Precio incorrecto.");
            }

        } while (precio <= 0);

        return precio;
    }

    public static void compraProductos() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        Producto p = buscarProducto(codigo);

        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();

        p.setStock(p.getStock() + cantidad);

        System.out.println("Compra registrada.");
    }

    public static void ventaProductos() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        Producto p = buscarProducto(codigo);

        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();

        if (cantidad > p.getStock()) {
            System.out.println("Stock insuficiente.");
            return;
        }

        p.setStock(p.getStock() - cantidad);

        System.out.println("Venta realizada.");
    }

    public static void listadoCompleto() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }

        for (Map.Entry<Integer, Producto> entry : productos.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    public static void listadoStockMinimo() {

        boolean hay = false;

        for (Producto p : productos.values()) {

            if (p.getStock() < p.getStockMin()) {
                System.out.println(p);
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No existen productos con stock bajo.");
        }
    }
}
