package PrimerTrimestre.RepasoExamen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    //Parametros para conectarse a la base de datos
    private static final String URL = "jdbc:postgresql://192.168.1.132:5432/postgres"; // ip de la MV, sino pondriamos localHost y ya
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void close (Connection conn){
        if (conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
            }
        }
    }
}