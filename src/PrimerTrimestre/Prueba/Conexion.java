package PrimerTrimestre.Prueba;

import java.sql.Connection; // CONEXION ACTIVA CON BD
import java.sql.DriverManager; // CONTROLA DRIVERS PERMITE CREAR CONEXIONES
import java.sql.SQLException; // EXCEPCIÓN EN CASO EN CASO DE ERROR CON BD ( CREDENCIALES.. )

// ESTA CLASE USA LA LIBRERÍA DE POSTGRES, GRACIAS A ESTE LIBRERÍA PODEMOS IMPORTAR
// CLASES QUE NOS PERMITEN ESTABLECER LA CONEXIÓN

public class Conexion {


    private static final String URL = "jdbc:postgresql://10.0.9.100:5432/postgresql";
    private static final String USUARIO = "postgres";
    private static final String PASS = "admin";

    // ESTÁTICO PARA LLAMARLO SIN CREAR UNA INSTANCIA DE LA CLASE ( Connection conex = Conexion.conexionBase(); )
    public static Connection conexionBase() {
        try {
            // UTILIZAMOS EL DRIVER DE POSTGRES
            Class.forName("org.postgresql.Driver");

            // MEDIANTE LOS PARÁMETROS DEFINIDOS ANTERIORMENTE DEFINIMOS LA CONEXIÓN
            Connection conex = DriverManager.getConnection(URL, USUARIO, PASS);
            System.out.println("Conexión exitosa con la base de datos");

            // SE DEVUELVE LA CONEXIÓN
            return conex;

        } catch (ClassNotFoundException e) {
            // EN CASO DE QUE NO ENCUENTRE EL DRIVER ( ERROR DE LA CLASE )
            System.out.println("Error: driver PostgreSQL no encontrado: " + e.getMessage());
            return null;

        } catch (SQLException e) {
            // ERROR AL CONECTAR A LA BASE DEBIDO A ALGÚN ERROR EN LOS PARÁMETROS, RED...
            System.out.println("Error al conectar: " + e.getMessage());
            return null;

        }
    }
}


