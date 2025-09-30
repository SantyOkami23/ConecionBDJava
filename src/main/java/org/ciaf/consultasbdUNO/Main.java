package org.ciaf.consultasbdUNO;


import org.ciaf.consultasbdUNO.managerconsultas.Consultas;

public class Main {
    public static void main(String[] args) {
        Consultas consultas = new Consultas();

       consultas.crearTabla();
        consultas.crearTablaProducto();
        consultas.insertarUsuario("Juan Pérez", "juan@example.com");
        consultas.insertarUsuario("Ana Gómez", "ana@example.com");

        System.out.println("Usuarios registrados:");
        consultas.listarUsuarios();
    }
}
