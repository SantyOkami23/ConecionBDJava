package org.ciaf.consultasbdCUATRO;

import org.ciaf.consultasbdTRES.PedirDatos;
public class MenuGeneral {

    private ConsultasUsuario usuarioDAO = new ConsultasUsuario();
    private ConsultasProducto productoDAO = new ConsultasProducto();

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== MENÚ GENERAL =====");
            System.out.println("1. CRUD Usuarios");
            System.out.println("2. CRUD Productos");
            System.out.println("0. Salir");

            opcion = PedirDatos.pedirEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuUsuarios();
                case 2 -> menuProductos();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void menuUsuarios() {
        int op;
        do {
            System.out.println("\n--- CRUD USUARIOS ---");
            System.out.println("1. Insertar");
            System.out.println("2. Listar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");

            op = PedirDatos.pedirEntero("Opción: ");
            switch (op) {
                case 1 -> {
                    String nombre = PedirDatos.pedirTexto("Nombre: ");
                    String email = PedirDatos.pedirTexto("Email: ");
                    usuarioDAO.insertar(nombre, email);
                }
                case 2 -> usuarioDAO.listar().forEach(System.out::println);
                case 3 -> {
                    int id = PedirDatos.pedirEntero("ID a actualizar: ");
                    String nombre = PedirDatos.pedirTexto("Nuevo nombre: ");
                    String email = PedirDatos.pedirTexto("Nuevo email: ");
                    usuarioDAO.actualizar(id, nombre, email);
                }
                case 4 -> {
                    int id = PedirDatos.pedirEntero("ID a eliminar: ");
                    usuarioDAO.eliminar(id);
                }
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (op != 0);
    }

    private void menuProductos() {
        int op;
        do {
            System.out.println("\n--- CRUD PRODUCTOS ---");
            System.out.println("1. Insertar");
            System.out.println("2. Listar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");

            op = PedirDatos.pedirEntero("Opción: ");
            switch (op) {
                case 1 -> {
                    String nombre = PedirDatos.pedirTexto("Nombre producto: ");
                    double precio = PedirDatos.pedirDecimal("Precio: ");
                    int idUsuario = PedirDatos.pedirEntero("ID usuario dueño: ");
                    productoDAO.insertar(nombre, precio, idUsuario);
                }
                case 2 -> productoDAO.listar().forEach(System.out::println);
                case 3 -> {
                    int id = PedirDatos.pedirEntero("ID a actualizar: ");
                    String nombre = PedirDatos.pedirTexto("Nuevo nombre: ");
                    double precio = PedirDatos.pedirDecimal("Nuevo precio: ");
                    int idUsuario = PedirDatos.pedirEntero("Nuevo ID usuario dueño: ");
                    productoDAO.actualizar(id, nombre, precio, idUsuario);
                }
                case 4 -> {
                    int id = PedirDatos.pedirEntero("ID a eliminar: ");
                    productoDAO.eliminar(id);
                }
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (op != 0);
    }
}

