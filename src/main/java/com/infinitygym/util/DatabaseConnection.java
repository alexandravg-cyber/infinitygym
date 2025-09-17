package main.java.com.infinitygym.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Datos de conexión a MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/infinitygym";
    private static final String USER = "root";
    private static final String PASSWORD = "admin123";

    // Método para obtener la conexión
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver de MySQL");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error: No se pudo conectar a la base de datos");
            System.out.println("URL: " + URL);
            System.out.println("Usuario: " + USER);
            e.printStackTrace();
        }
        return connection;
    }

    // Método para probar la conexión
    public static void main(String[] args) {
        getConnection();
    }
}