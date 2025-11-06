package PrimerTrimestre.Prueba;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class InventarioTiendaDAO {

    public boolean insertar(InventarioTienda inventario) {
        String sql = "INSERT INTO InventarioTenda (IdVehiculo, PrezoMayorista, PrezoVenta, PorcentaxeOferta) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, inventario.getIdVehiculo());
            ps.setBigDecimal(2, inventario.getPrezoMayorista());
            ps.setBigDecimal(3, inventario.getPrezoVenta());
            ps.setInt(4, inventario.getPorcentaxeOferta());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar en inventario: " + e.getMessage());
            return false;
        }
    }

    public List<InventarioTienda> leerTodos() {
        List<InventarioTienda> inventarios = new ArrayList<>();
        String sql = "SELECT * FROM InventarioTenda";
        try (Connection conn = Conexion.conexionBase();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                InventarioTienda i = new InventarioTienda(
                        rs.getInt("Id"),
                        rs.getInt("IdVehiculo"),
                        rs.getBigDecimal("PrezoMayorista"),
                        rs.getBigDecimal("PrezoVenta"),
                        rs.getInt("PorcentaxeOferta")
                );
                inventarios.add(i);
            }
        } catch (SQLException e) {
            System.err.println("Error al leer todo el inventario: " + e.getMessage());
        }
        return inventarios;
    }

    public List<InventarioTienda> leerPorVehiculo(int idVehiculo) {
        List<InventarioTienda> inventarios = new ArrayList<>();
        String sql = "SELECT * FROM InventarioTenda WHERE IdVehiculo = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                InventarioTienda i = new InventarioTienda(
                        rs.getInt("Id"),
                        rs.getInt("IdVehiculo"),
                        rs.getBigDecimal("PrezoMayorista"),
                        rs.getBigDecimal("PrezoVenta"),
                        rs.getInt("PorcentaxeOferta")
                );
                inventarios.add(i);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar inventario por vehículo: " + e.getMessage());
        }
        return inventarios;
    }

    public boolean actualizar(InventarioTienda inventario) {
        String sql = "UPDATE InventarioTenda SET PrezoMayorista = ?, PrezoVenta = ?, PorcentaxeOferta = ? WHERE Id = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, inventario.getPrezoMayorista());
            ps.setBigDecimal(2, inventario.getPrezoVenta());
            ps.setInt(3, inventario.getPorcentaxeOferta());
            ps.setInt(4, inventario.getId());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar inventario: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM InventarioTenda WHERE Id = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar inventario: " + e.getMessage());
            return false;
        }
    }
}
