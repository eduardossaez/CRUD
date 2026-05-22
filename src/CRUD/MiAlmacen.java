package CRUD;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MiAlmacen {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Producto> productos = new ArrayList<>();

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
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 9);
    }

    public static void mostrarMenu() {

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

        int opcion = -1;

        try {
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Debe introducir un número.");
        } finally {
            sc.nextLine();
        }

        return opcion;
    }
    public static void nuevoProducto() {
        try {
            System.out.print("Código: ");
            int codigo = sc.nextInt();
            sc.nextLine();
            if (buscarProducto(codigo) != null) {
                System.out.println("Ya existe un producto con ese código.");
                return;
            }
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Stock: ");
            int stock = sc.nextInt();
            System.out.print("Stock mínimo: ");
            int stockMin = sc.nextInt();
            float precio = leerPrecio();
            if (stock < 0 || stockMin < 0) {
                System.out.println("Stock inválido.");
                return;
            }

            Producto p = new Producto(codigo, nombre, stock, stockMin, precio);
            productos.add(p);

            System.out.println("Producto añadido correctamente.");
        } catch (InputMismatchException e) {
            System.out.println("Error de formato.");
            sc.nextLine();
        }
    }
    public static Producto buscarProducto(int codigo) {

        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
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
        System.out.print("¿Confirmar borrado? (s/n): ");
        sc.nextLine();
        String respuesta = sc.nextLine();
        if (respuesta.equalsIgnoreCase("s")) {
            productos.remove(p);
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
        float nuevoPrecio = leerPrecio();
        p.setPrecio(nuevoPrecio);
        System.out.println("Precio actualizado.");
    }
    public static float leerPrecio() {
        float precio;
        do {
            System.out.print("Precio: ");
            precio = sc.nextFloat();

            if (precio <= 0) {
                System.out.println("El precio debe ser mayor que 0.");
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
        System.out.print("Cantidad comprada: ");
        int cantidad = sc.nextInt();
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida.");
            return;
        }
        p.setStock(p.getStock() + cantidad);
        System.out.println("Stock actualizado.");
    }
    public static void ventaProductos() {

        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.print("Cantidad vendida: ");
        int cantidad = sc.nextInt();
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida.");
            return;
        }
        if (cantidad > p.getStock()) {
            System.out.println("No hay suficiente stock.");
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
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
    public static void listadoStockMinimo() {
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getStock() < p.getStockMin()) {
                System.out.println(p);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay productos con stock bajo.");
        }
    }
}