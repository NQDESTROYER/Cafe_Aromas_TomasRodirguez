package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectorCafeAromas_Db {

    // Coneccion a las mysql
    private static final String URL = "jdbc:mysql://localhost:3306/cafe_aromas_db?serverTimezone=UTC";
    private static final String USER = "PRUEBAPOO";
    private static final String PASS_ENCRIPTADA = "Wzy76;69896=)";

    private static Connection conexion = null;

    public static Connection getConnection() {
        if (conexion == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String passDesencriptada = EncriptadorPurificador.desencriptar(PASS_ENCRIPTADA);
                conexion = DriverManager.getConnection(URL, USER, passDesencriptada);
            } catch (ClassNotFoundException e) {
                System.err.println("Error: No se encontro el driver JDBC.");
                e.printStackTrace();
            } catch (SQLException e) {
                System.err.println("Error de conexion. Revise URL, USER, PASS, y que MySQL este corriendo.");
                e.printStackTrace();
            }
        }
        return conexion;
    }
}
