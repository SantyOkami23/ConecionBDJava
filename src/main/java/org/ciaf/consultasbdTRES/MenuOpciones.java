package org.ciaf.consultasbdTRES;

import org.ciaf.consultasbdDOS.consultas.Consultas;

public class MenuOpciones {

    private Consultas dao;

    public MenuOpciones() {
        dao = new Consultas();
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== MENÚ USUARIOS =====");
            System.out.println("1. Insertar usuario");
            System.out.println("2. Buscar usuario por ID");
            System.out.println("3. Listar usuarios");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("0. Salir");

            opcion = PedirDatos.pedirEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> insertar();
                case 2 -> buscar();
                case 3 -> listar();
                case 4 -> actualizar();
                case 5 -> eliminar();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void insertar() {
        String nombre = PedirDatos.pedirTexto("Ingrese nombre: ");
        String email = PedirDatos.pedirTexto("Ingrese email: ");
        if (dao.insertarUsuario(nombre, email)) {
            System.out.println(" Usuario insertado correctamente.");
        } else {
            System.out.println(" Error al insertar usuario.");
        }
    }

    private void buscar() {
        int id = PedirDatos.pedirEntero("Ingrese ID del usuario a buscar: ");
        System.out.println(dao.buscarUsuarioPorId(id));
    }

    private void listar() {
        System.out.println("Listado de usuarios:");
        dao.listarUsuarios().forEach(System.out::println);
    }

    private void actualizar() {
        int id = PedirDatos.pedirEntero("Ingrese ID del usuario a actualizar: ");
        String nuevoNombre = PedirDatos.pedirTexto("Nuevo nombre: ");
        String nuevoEmail = PedirDatos.pedirTexto("Nuevo email: ");
        if (dao.actualizarUsuario(id, nuevoNombre, nuevoEmail)) {
            System.out.println(" Usuario actualizado correctamente.");
        } else {
            System.out.println(" Error al actualizar usuario.");
        }
    }

    private void eliminar() {
        int id = PedirDatos.pedirEntero("Ingrese ID del usuario a eliminar: ");
        if (dao.eliminarUsuario(id)) {
            System.out.println(" Usuario eliminado correctamente.");
        } else {
            System.out.println(" Error al eliminar usuario.");
        }
    }
}

