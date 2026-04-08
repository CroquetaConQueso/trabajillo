package org.example.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Connection conn = null;

    private Conexion(){}

    public static Connection conexion() throws SQLException {
        if (conn == null) {
            String URL = System.getenv("DB_URL");
            String USER = System.getenv("DB_USER");
            String PASS = System.getenv("DB_PASS");

            if (URL == null || USER == null || PASS == null) {
                throw new SQLException("Las variables de entorno no se encuentran especificadas");
            }

            conn = DriverManager.getConnection(URL, USER, PASS);
        }
        return conn;
    }
}
