package PrimerTrimestre.RepasoExamen;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class Main {

    // MÉTODO AÑADIDO: Ejecuta el script de creación de tablas
    private static void resetDatabase(Connection conn) {
        // Ejecutamos las sentencias de eliminación y creación de tablas
        String script =
                "DROP TABLE IF EXISTS InventarioTenda CASCADE; " +
                        "DROP TABLE IF EXISTS Vehiculo CASCADE; " +
                        "CREATE TABLE Vehiculo (Id SERIAL PRIMARY KEY, Modelo VARCHAR(255) NOT NULL, Marca VARCHAR(255), Ano INT, Descripcion VARCHAR(255)); " +
                        "CREATE TABLE InventarioTenda (Id SERIAL PRIMARY KEY, IdVehiculo INTEGER, PrezoMayorista DECIMAL(10, 2), PrezoVenta DECIMAL(10, 2), PorcentaxeOferta INT, FOREIGN KEY (IdVehiculo) REFERENCES Vehiculo(Id));";

        try (Statement stmt = conn.createStatement()) {
            // Nota: Esta forma de ejecutar múltiples sentencias funciona en PostgreSQL.
            stmt.executeUpdate(script);
            System.out.println("Base de datos reinicializada: Tablas Vehiculo e InventarioTenda creadas.");
        } catch (SQLException e) {
            System.err.println("Error al ejecutar el script de reinicialización de la BD: " + e.getMessage());
            // Si da error, puede que el driver no soporte múltiples sentencias. En ese caso, deberías ejecutar las sentencias una por una.
        }
    }

    public static void main(String[] args) throws SQLException {

        //Comprobar que tenemos conexion con la BD
        Connection conn = ConexionBD.getConnection();

        resetDatabase(conn);

        if (conn != null) {
            ConexionBD.close(conn);
            System.out.println("Conexion cerrada");
        }


        //INICIAMOS EL DAO DE VEHICULO
        VehiculoDAO vehiculoDAO = new VehiculoDAO();

        //INSERTAR
        //Creamos los objetos Vehiculo que vamos a insertar
        Vehiculo mustang = new Vehiculo(0, "Mustang", "Ford", 2021, "Deportivos americanos icónicos.");
        Vehiculo modelS = new Vehiculo(0, "Model S", "Tesla", 2023, "Sedán eléctrico de luxo con gran autonomía.");
        Vehiculo civic = new Vehiculo(0, "Civic", "Honda", 2020, "Compacto de gran fiabilidade.");
        Vehiculo corvette = new Vehiculo(0, "Corvette", "Chevrolet", 2022, "Deportivo americano con motor V8.");
        Vehiculo prius = new Vehiculo(0, "Prius", "Toyota", 2022, "Híbrido de baixo consumo e ecolóxico.");

        System.out.println("--1. Insertando Vehiculos--");
        vehiculoDAO.insertarVehiculo(mustang);
        vehiculoDAO.insertarVehiculo(modelS);
        vehiculoDAO.insertarVehiculo(civic);
        vehiculoDAO.insertarVehiculo(corvette);
        vehiculoDAO.insertarVehiculo(prius);

        //READ
        System.out.println("--2. IDs asignados ( read )");
        List<Vehiculo> listaVehiculos = vehiculoDAO.consultarVehiculos();

        //iteramos y listamos
        System.out.printf("Vehículos encontrados: %d%n", listaVehiculos.size());
        System.out.println("------------------------------------------");

        for (Vehiculo v : listaVehiculos) {
            System.out.printf("ID: %d | Marca: %s | Modelo: %s | Ano: %d%n",
                    v.getID(), v.getMarca(), v.getModelo(), v.getAno());
        }


        // INICIAMOS EL DAO DE INVENTARIOTENDA
        InventarioTiendaDAO inventarioTienda = new InventarioTiendaDAO();

        //INSERT

        // Definimos los datos de inventario
        Object[][] datosInventario = {
                {"25000.00", "30000.00", 10},
                {"40000.00", "50000.00", 12},
                {"18000.00", "22000.00", 5},
                {"60000.00", "70000.00", 8},
                {"25000.00", "30000.00", 6}
        };
        try {
            for (int i = 0; i < listaVehiculos.size(); i++) {

                //usamos el indice en el bucle
                Vehiculo vehiculoActual = listaVehiculos.get(i);
                Object[] datosActuales = datosInventario[i];

                InventarioTienda inv = new InventarioTienda(
                        0,
                        (int) datosActuales[2],
                        new BigDecimal((String) datosActuales[1]),
                        new BigDecimal((String) datosActuales[0]),
                        vehiculoActual.getID() // Clave Foránea
                );
                inventarioTienda.insertarInventario(inv);
                System.out.printf("Inventario insertado: ID=%d (Vehículo: %s)%n",
                        inv.getId(), vehiculoActual.getModelo());
            }
        } catch (Exception e) {
            System.out.println("error");
            e.printStackTrace();
        }

        // UPDATE ENGADIR 15 PUNTOS, se hace antes q el read para asi mostar el resultado final de una
        InventarioTiendaDAO inventarioDAO = new InventarioTiendaDAO();
        int puntosSumar = 15;

        System.out.println("Actualizando el porcentaje oferta +15 puntos");
        int filasActualizadas = inventarioDAO.actualizarPrecio(puntosSumar);

        System.out.printf("Actualización completada: %d registros afectados.%n", filasActualizadas);


        //READ por un ID
        System.out.println("--Lista precio actual del mustang");

        int idMustang = mustang.getID(); // obtenemos el id del mustang

        InventarioTienda inventarioMustang = InventarioTiendaDAO.consultarInventarioIDVehiculo(idMustang);
        if (inventarioMustang != null) {

            //obtenemos los valores PrezoVenta y Oferta
            BigDecimal precioVenta = inventarioMustang.getPrezoVenta();
            int porcentajeOferta = inventarioMustang.getPorcentaxeOferta();

            //Calculamos el precio final
            BigDecimal factorDescuento = new BigDecimal(porcentajeOferta).divide(
                    new BigDecimal("100"), 4, java.math.RoundingMode.HALF_UP);

            BigDecimal factorMultiplicador = BigDecimal.ONE.subtract(factorDescuento); //calcular el factor multiplicador

            BigDecimal precioFinal = precioVenta.multiply(factorMultiplicador)// calculamos el precio venta
                    .setScale(2, java.math.RoundingMode.HALF_UP);

            System.out.printf("   > Ford Mustang (ID: %d)%n", idMustang);
            System.out.printf("     - Prezo Base: %.2f €%n", precioVenta);
            System.out.printf("     - Oferta Aplicada: %d%%%n", porcentajeOferta);
            System.out.printf("     - **PREZO FINAL: %.2f €**%n", precioFinal);

        } else {
            System.out.println("   > Error: No se encontró el registro de inventario para el Ford Mustang.");
        }


        //SERIALIZACION

        System.out.println("Iniciando serializacion");

        // Obtener la lista de la BD (es necesario usar el DAO de nuevo)
        List<Vehiculo> listaVehiculosParaSerializar = vehiculoDAO.consultarVehiculos();

        // Llamamos al metodo serializar
        GestionFicheros.serializarVehiculos(listaVehiculosParaSerializar);


        //DESERILIZAION
        System.out.println("\n-- DESERIALIZANDO Y LISTANDO VEHÍCULOS --");
        List<Vehiculo> listaRecuperada = GestionFicheros.deserializarVehiculo();

        if (listaRecuperada != null) {
            System.out.println("Contenido de la lista: ");
            for (Vehiculo v : listaRecuperada) {
                // Utilizamos el método toString() de la clase Vehiculo para mostrar los datos
                System.out.println(v.toString());
            }
        } else
            System.out.println("error");


        // 8. EXPORTAR a XML o contido da táboa Vehiculo
// *****************************************************************

        System.out.println("\n--- 8. EXPORTANDO VEHÍCULOS A XML ---");

// 1. Necesitas la lista de vehículos consultada de la BD antes de serializar
// (Usaremos la lista que obtuviste en el Paso 6, que contiene los 5 vehículos)
        List<Vehiculo> listaVehiculosParaExportar = vehiculoDAO.consultarVehiculos();

// 2. Llamada a la función de exportación
        GestionFicheros.exportarVehiculosAXml(listaVehiculosParaExportar);

    }
}
