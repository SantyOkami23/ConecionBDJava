package org.ciaf.consultasbdDOS.consultas;

import org.ciaf.consultasbdUNO.conexion.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Consultas {

    // INSERTAR
    public boolean insertarUsuario(String nombre, String email) {
        String sql = "INSERT INTO usuario (nombre, email) VALUES (?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, email);

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error insertando usuario: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR POR ID
    public String buscarUsuarioPorId(int id) {
        String sql = "SELECT nombre, email FROM usuario WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return "Usuario: " + rs.getString("nombre") + " - " + rs.getString("email");
            }

        } catch (SQLException e) {
            System.out.println("Error buscando usuario: " + e.getMessage());
        }
        return "No encontrado";
    }

    // LISTAR TODOS
    public List<String> listarUsuarios() {
        List<String> usuarios = new ArrayList<>();
        String sql = "SELECT id, nombre, email FROM usuario";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                usuarios.add(rs.getInt("id") + " - " +
                             rs.getString("nombre") + " - " +
                             rs.getString("email"));
            }

        } catch (SQLException e) {
            System.out.println("Error listando usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    // ACTUALIZAR
    public boolean actualizarUsuario(int id, String nuevoNombre, String nuevoEmail) {
        String sql = "UPDATE usuario SET nombre = ?, email = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoNombre);
            stmt.setString(2, nuevoEmail);
            stmt.setInt(3, id);

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizando usuario: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando usuario: " + e.getMessage());
            return false;
        }
    }
}

