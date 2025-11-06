package PrimerTrimestre.RepasoExamen;

import java.sql.*;

public class InventarioTiendaDAO {

    //Metodos DAO DE INVENTARIOTIENDA

    //INSERTAR
    public int insertarInventario(InventarioTienda inventarioTienda) throws SQLException {
        String sql = "INSERT INTO inventarioTenda (idvehiculo, prezomayorista, prezoventa, porcentaxeoferta) VALUES (?, ?, ?, ?)";

        int idGenerado = -1;

        //usar un try-with-resources para garantizar el cierre de los recursos
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            //Establecemos los parametros
            pstmt.setInt(1, inventarioTienda.getIdVehiculo());
            pstmt.setBigDecimal(2, inventarioTienda.getPrezoMayorista());
            pstmt.setBigDecimal(3, inventarioTienda.getPrezoVenta());
            pstmt.setInt(4, inventarioTienda.getPorcentaxeOferta());

            //Ejecutamos la insercion
            int filasAfectadas = pstmt.executeUpdate();

            // 3. RECUPERAR LA CLAVE GENERADA (Igual que en VehiculoDAO)
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGenerado = rs.getInt(1);
                        inventarioTienda.setId(idGenerado); // Actualizamos el DTO InventarioTienda
                    }
                }
            }
        }
        return idGenerado;
    }

    public static InventarioTienda consultarInventarioIDVehiculo(int idVehiculo) {
        InventarioTienda inventario = null;

        String sql = "SELECT Id, IdVehiculo, PrezoMayorista, PrezoVenta, PorcentaxeOferta FROM InventarioTenda WHERE IdVehiculo = ?";

        try (Connection conn = ConexionBD.getConnection();
             // Usamos PreparedStatement porque tenemos un parámetro (?)
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            //establecemos el parametro( id del vehiculo )
            pstmt.setInt(1, idVehiculo);

            try (ResultSet rs = pstmt.executeQuery()) {
                // Solo esperamos un resultado (WHERE IdVehiculo = ?)
                if (rs.next()) {
                    // Crea un nuevo objeto InventarioTienda con los datos de la fila
                    inventario = new InventarioTienda(
                            rs.getInt("Id"),
                            rs.getInt("PorcentaxeOferta"),
                            rs.getBigDecimal("PrezoVenta"),
                            rs.getBigDecimal("PrezoMayorista"),
                            rs.getInt("IdVehiculo")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("error");
            e.printStackTrace();
        }
        return inventario;

    }
    public  int actualizarPrecio (int puntosEXTRA){
        String sql = "UPDATE InventarioTenda SET PorcentaxeOferta = PorcentaxeOferta + ?";
        int filasAfectadas = 0;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            //establecemos el parametro ( 15 puntos )
            pstmt.setInt(1, puntosEXTRA);

            //ejecutamos
            filasAfectadas = pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error");
            e.printStackTrace();
        }
        return filasAfectadas;
    }
}
