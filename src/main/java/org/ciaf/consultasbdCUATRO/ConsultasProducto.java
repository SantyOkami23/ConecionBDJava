package org.ciaf.consultasbdCUATRO;


import org.ciaf.consultasbdUNO.conexion.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasProducto {

    public boolean insertar(String nombre, double precio, int idUsuario) {
        String sql = "INSERT INTO productos (nombre, precio, id_usuario) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setDouble(2, precio);
            stmt.setInt(3, idUsuario);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertando producto: " + e.getMessage());
            return false;
        }
    }

    public List<String> listar() {
        List<String> productos = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.precio, u.nombre AS usuario " +
                     "FROM productos p LEFT JOIN usuario u ON p.id_usuario = u.id";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                productos.add(rs.getInt("id") + " - " +
                              rs.getString("nombre") + " - $" +
                              rs.getDouble("precio") + " (Usuario: " +
                              rs.getString("usuario") + ")");
            }
        } catch (SQLException e) {
            System.out.println("Error listando productos: " + e.getMessage());
        }
        return productos;
    }

    public boolean actualizar(int id, String nombre, double precio, int idUsuario) {
        String sql = "UPDATE productos SET nombre=?, precio=?, id_usuario=? WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setDouble(2, precio);
            stmt.setInt(3, idUsuario);
            stmt.setInt(4, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error actualizando producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminando producto: " + e.getMessage());
            return false;
        }
    }
}

