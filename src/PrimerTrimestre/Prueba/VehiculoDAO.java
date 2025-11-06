package PrimerTrimestre.Prueba;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// PERMITE HACER CRUD ( Crear, Leer, Actualizar, Eliminar ) SOBRE LA TABLA
public class VehiculoDAO {
    public boolean insertar(Vehiculo vehiculo) {
        // INSERCIÓN SQL, NO INCLUYE ID PORQUE ES SERIAL ( AUTOGENERADA EN POSRGRES )
        String sql = "INSERT INTO Vehiculo (Modelo, Marca, Ano, Descripcion) VALUES (?, ?, ?, ?)";

        // ACTIVAMOS LA CONEXIÓN
        try (Connection conn = Conexion.conexionBase();

             // LE DECIMOS A JAVA QUE NOS PREPARE LA CONSULTA INDICADA PARA EJECUTARLA LUEGO
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // RELLENAMOS LOS HUECOS CON MÉTODOS COMO setString SetInt...
            // LA PRIMERA '?' -> Modelo ( 1er PARÁMETRO DE LA TABLA )... ASÍ SUCESÍBAMENTE...
            ps.setString(1, vehiculo.getModelo());
            ps.setString(2, vehiculo.getMarca());
            ps.setInt(3, vehiculo.getAno());
            ps.setString(4, vehiculo.getDescripcion());

            // PARA INSERT, UPDATE, DELETE -> executeUpdate(); ( PARA SELECT -> ps.executeQuery )
            // EJECUTA INSERT
            int filasAfectadas = ps.executeUpdate();
            // DEVUELVE CUANTAS FILAS FUERON INSERTADAS
            return filasAfectadas > 0;
            // SI TODO ESTÁ BIEN DEVUELVE TRUE
        } catch (SQLException e) {
            System.err.println("Error al insertar vehículo: " + e.getMessage());
            return false;
        }
    }

    // MÉTODO PARA LEER TODOS LOS VEHÍCULOS DE LA BASE ( DEVUELVE UNA LISTA DE OBJETOS )
    public List<Vehiculo> leerTodos() {
        // CREA UNA LISTA PARA GUARDAR LOS RESULTADOS
        List<Vehiculo> vehiculos = new ArrayList<>();
        // CONSULTA QUE TRAE TODAS LAS COLUMNAS Y FILAS DE LA TABLA
        String sql = "SELECT * FROM Vehiculo";
        // ABRIMOS LA CONEXIÓN, CREAMOS UN STATEMENT ( NO NECESITA '?' ASÍ QUE NO USA PREPAREDSTATEMENT ) )
        // AL EJECUTAR LA CONSULTA SE GUARDA EL RESULTADO EN 'rs' ( ResultSet )
        try (Connection conn = Conexion.conexionBase();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // rs.next() ITERA POR LAS FILAS, ESTE PROCESO SE REPITE MIENTRAS EXISTAN FILAS
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                // USA SETTERS PARA ASIGNAR LOS VALORES QUE VIENEN DE LA BASE, ASIGNÁNDOLOS EN LA LISTA v
                v.setId(rs.getInt("Id"));
                v.setModelo(rs.getString("Modelo"));
                v.setMarca(rs.getString("Marca"));
                v.setAno(rs.getInt("Ano"));
                v.setDescripcion(rs.getString("Descripcion"));
                vehiculos.add(v);
            }
        }
        // SI HAY ERROR, LO MUESTRA, PERO NO LANZA LA EXCEPCIÓN, DEVUELVE EN TODO CASO LA LISTA ( PUDIENDO ESTA ESTAR VACÍA )
        catch (SQLException e) {
            System.err.println("Error al leer todos los vehículos: " + e.getMessage());
        }
        return vehiculos;
    }

    // BUSCAR VEHÍCULOS POR NOMBRE DE MODELO
    public List<Vehiculo> leerPorModelo(String modelo) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        // CONSULTA CON CONDICIÓN, USA '?' PORQUE EL VALOR DE MODELO ES VARIABLE EN ESTA CONSULTA
        String sql = "SELECT * FROM Vehiculo WHERE Modelo = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // RELLENA '?' CON EL VALOR DE MODELO ( MODELO SE ENCUENTRA EN LA PRIMERA POSICIÓN DE LA TABLA )
            ps.setString(1, modelo);
            ResultSet rs = ps.executeQuery();

            // IGUAL QUE EN EL ANTERIOR MÉTODO, CREA OBJETOS Y LOS AÑADE A LA LISTA
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                v.setId(rs.getInt("Id"));
                v.setModelo(rs.getString("Modelo"));
                v.setMarca(rs.getString("Marca"));
                v.setAno(rs.getInt("Ano"));
                v.setDescripcion(rs.getString("Descripcion"));
                vehiculos.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar vehículos por modelo: " + e.getMessage());
        }
        return vehiculos;
    }

    // MÉTODO QUE ACTUALIZA UN VEHÍCULO EXISTENTE MEDIANTE SU 'id'
    public boolean actualizar(Vehiculo vehiculo) {
        // ACTUALIZA TODOS LOS CAMPOS EXCEPTO 'id', QUE USA WHERE
        String sql = "UPDATE Vehiculo SET Modelo = ?, Marca = ?, Ano = ?, Descripcion = ? WHERE Id = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // RELLENA LOS 5 PARÁMETROS, LOS PRIMEROS 4, VALORES NUEVOS, EL 5º SE TRATA DEL 'id' DEL VEHÍCULO A ACTUALIZAR
            ps.setString(1, vehiculo.getModelo());
            ps.setString(2, vehiculo.getMarca());
            ps.setInt(3, vehiculo.getAno());
            ps.setString(4, vehiculo.getDescripcion());
            ps.setInt(5, vehiculo.getId());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar vehículo: " + e.getMessage());
            return false;
        }
    }


    // BORRAR UN VEHÍCULO DE LA TABLA SEGÚN SU ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM Vehiculo WHERE Id = ?";
        try (Connection conn = Conexion.conexionBase();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar vehículo: " + e.getMessage());
            return false;
        }
    }
}
