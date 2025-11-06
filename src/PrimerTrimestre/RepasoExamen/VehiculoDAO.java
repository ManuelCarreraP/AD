package PrimerTrimestre.RepasoExamen;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    //Metodos DAO

    // INSERTAR
    public int insertarVehiculo(Vehiculo vehiculo) {
        String sql = "INSERT INTO Vehiculo (Modelo, Marca, Ano, Descripcion) VALUES (?, ?, ?, ?)";
        int idGenerado = -1;

        //usar un try-with-resources para garantizar el cierre de los recursos
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            //Establecemos los parametros
            pstmt.setString(1, vehiculo.getModelo());
            pstmt.setString(2, vehiculo.getMarca());
            pstmt.setInt(3, vehiculo.getAno());
            pstmt.setString(4, vehiculo.getDescripcion());

            //Ejecutamos la insercion
            int filasAfectadas = pstmt.executeUpdate();

            //RECUPERAR LA CLAVE GENERADA
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGenerado = rs.getInt(1);
                        vehiculo.setID(idGenerado);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro SQL ao insertar vehículo: " + e.getMessage());
            e.printStackTrace();
        }
        return idGenerado;
    }

    // READ
    public List<Vehiculo> consultarVehiculos() {
        List<Vehiculo> vehiculos = new ArrayList<>();
        String sql = "SELECT Id, Modelo, Marca, Ano, Descripcion FROM Vehiculo";

        try (Connection conn = ConexionBD.getConnection();
             // Utilizamos Statement porque no hay parámetros de entrada variables.
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {  //ejecuta la consulta

            //itera sobre los resultados obtenidos
            while (rs.next())  { //hace que pase a la siguiente fila/registro en la BD
                //crea un nuevo objeto vehiculo con los datos de cada fila
                Vehiculo v = new Vehiculo(
                        rs.getInt("ID"),
                        rs.getString("Modelo"),
                        rs.getString("Marca"),
                        rs.getInt("Ano"),
                        rs.getString("Descripcion")
                );
                // añadir el objeto a la lista
                vehiculos.add(v);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar vehículos: " + e.getMessage());
            e.printStackTrace();
        }

        //devolvemos la lista
        return vehiculos;
    }
}
