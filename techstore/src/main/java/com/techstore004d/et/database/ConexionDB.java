package com.techstore004d.et.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // Agregue la conexion con la base de datos (Oracle usuario_desarrollador) PK y FK y conexión JDBC
    // OPCIÓN A: En laboratorios Duoc
    // private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";
    // OPCIÓN B: En casa Docker
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
    private static final String USER = "usuario_desarrollador";
    private static final String PASS = "123456";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (Connection conn = obtenerConexion()) {
            System.out.println("Oracle conectado exitosamente");
        } catch (SQLException e) {
            System.out.println("Error a conectarse con Oracle" + e.getMessage());
        }
    }
}