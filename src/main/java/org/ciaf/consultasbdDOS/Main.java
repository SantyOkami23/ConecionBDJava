package org.ciaf.consultasbdDOS;

import org.ciaf.consultasbdDOS.consultas.Consultas;

public class Main {
    public static void main(String[] args) {
        Consultas dao = new Consultas();

        // Insertar
        dao.insertarUsuario("Juan", "juan@email.com");

        // Buscar
        System.out.println(dao.buscarUsuarioPorId(1));

        // Listar
        dao.listarUsuarios().forEach(System.out::println);

        // Actualizar
        dao.actualizarUsuario(1, "Juanito", "juanito@email.com");

        // Eliminar
        dao.eliminarUsuario(1);
    }
}
