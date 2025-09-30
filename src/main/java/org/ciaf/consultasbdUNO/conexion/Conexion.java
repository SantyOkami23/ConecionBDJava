package org.ciaf.consultasbdUNO.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:sqlite:C:/Users/PC/Downloads/PruebaBD/bdprueba";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }


}

