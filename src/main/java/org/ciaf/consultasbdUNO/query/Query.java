package org.ciaf.consultasbdUNO.query;

public class Query {
    public static final String CREATE_TABLE_USUARIO =
            "CREATE TABLE IF NOT EXISTS usuario (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre TEXT NOT NULL, " +
            "email TEXT  NOT NULL" +
            ");";


    public static final String CREATE_TABLE_PRODUCTO =
            "CREATE TABLE productos (\n" +
                    "    id INTEGER  PRIMARY KEY AUTOINCREMENT,\n" +
                    "    nombre VARCHAR(100) NOT NULL,\n" +
                    "    precio DECIMAL(10,2) NOT NULL,\n" +
                    "    id_usuario INT,\n" +
                    "    FOREIGN KEY (id_usuario) REFERENCES usuario(id)\n" +
                    ");";

    public static final String INSERT_USUARIO =
            "INSERT INTO usuario(nombre, email) VALUES(?, ?);";

    public static final String SELECT_ALL =
            "SELECT * FROM usuario;";
}
