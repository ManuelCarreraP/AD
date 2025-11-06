package PrimerTrimestre.Examen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:postgresql://10.0.9.100:5432/postgresql";
    private static final String USUARIO = "postgres";
    private static final String PASS = "admin";

    public static Connection conexionBase(){
        try {
            Class.forName("org.postgresql.Driver");

            Connection conex = DriverManager.getConnection(URL, USUARIO, PASS);

            return conex;

        } catch (ClassNotFoundException e){
            System.err.println("Error: driver PostgresSQL no encontrado: " + e.getMessage());
            return null;

        } catch (SQLException e){
            System.err.println("Error al conectar: " + e.getMessage());
            return null;
        }
    }

}
