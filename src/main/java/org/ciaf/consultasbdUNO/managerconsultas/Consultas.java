package org.ciaf.consultasbdUNO.managerconsultas;

import org.ciaf.consultasbdUNO.conexion.Conexion;
import org.ciaf.consultasbdUNO.query.Query;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Consultas {

    public void crearTabla() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(Query.CREATE_TABLE_USUARIO);
            System.out.println("Tabla usuario creada o ya existía.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void crearTablaProducto() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(Query.CREATE_TABLE_PRODUCTO);
            System.out.println("Tabla PRODUCTO creada o ya existía.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertarUsuario(String nombre, String email) {
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.INSERT_USUARIO)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            System.out.println("Usuario insertado: " + nombre);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void listarUsuarios() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(Query.SELECT_ALL)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getString("email")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
