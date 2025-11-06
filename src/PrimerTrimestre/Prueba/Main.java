package PrimerTrimestre.Prueba;

// IMPORTAMOS java.io PARA FILEWRITER ( FICHERO DE TEXTO FINAL )
// BigDecimal PARA CÁLCULOS EXACTOS
// List PARA MANEJAR LAS COLECCIONES TANTO DE VEHÍCULOS COMO DE INVENTARIO
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // CREAMOS LAS INSTANCIAS DAO PARA ACCEDER A LA BASE DE DATOS
        VehiculoDAO vehiculoDAO = new VehiculoDAO();
        InventarioTiendaDAO inventarioDAO = new InventarioTiendaDAO();

        // INSERTAMOS LOS VEHÍCULOS INDICADOS EN EL ENUNCIADO... ( SIN Id PORQUE ES AUTOGENERADO )
        System.out.println("Insertando vehículos...");
        vehiculoDAO.insertar(new Vehiculo("Ford Mustang", "Ford", 2021, "Deportivos americanos icónicos."));
        vehiculoDAO.insertar(new Vehiculo("Tesla Model S", "Tesla", 2023, "Sedán eléctrico de luxo con gran autonomía."));
        vehiculoDAO.insertar(new Vehiculo("Honda Civic", "Honda", 2020, "Compacto de gran fiabilidade."));
        vehiculoDAO.insertar(new Vehiculo("Chevrolet Corvette", "Chevrolet", 2022, "Deportivo americano con motor V8."));
        vehiculoDAO.insertar(new Vehiculo("Toyota Prius", "Toyota", 2022, "Híbrido de baixo consumo e ecolóxico."));

        // CONSULTAMOS LOS Ids DE LOS VEHÍCULOS INSERTADOS ANTERIORMENTE
        System.out.println("\nIDs de los vehículos insertados:");

        // HACEMOS LA LISTA vehiculos DE vehiculo QUE ES IGUAL A LA INSTANCIA DAO CREADA ANTERIORMENTE USANDO EL MÉTODO leerTodos
        List<Vehiculo> vehiculos = vehiculoDAO.leerTodos();

        // CREAMOS BUCLE QUE ITERARÁ EN LA LISTA CREADA ANTERIORMENTE IMPRIMIENDO EL ID DE CADA COCHE ( JUNTO CON EL MODELO PARA VERLO CON CLARIDAD )
        for (Vehiculo v : vehiculos) {
            System.out.println("ID: " + v.getId() + " → " + v.getModelo());
        }

        // INSERTAMOS LOS DATOS SOLICITADOS EN InventarioTenda
        System.out.println("\nInsertando en InventarioTenda...");

        // VERIFICAMOS QUE HAYA AL MENOS 5 VEHÍCULOS
        if (vehiculos.size() >= 5) {

            // CORREGIDO: Usar el constructor correcto de InventarioTienda
            // El constructor que estamos usando solo recibe 4 parámetros, no 5
            inventarioDAO.insertar(new InventarioTienda(
                    0, // ID se genera automáticamente
                    vehiculos.get(0).getId(), // MUSTANG
                    new BigDecimal("25000.00"),
                    new BigDecimal("30000.00"),
                    10
            ));
            inventarioDAO.insertar(new InventarioTienda(
                    0, // ID se genera automáticamente
                    vehiculos.get(1).getId(), // TESLA
                    new BigDecimal("40000.00"),
                    new BigDecimal("50000.00"),
                    12
            ));
            inventarioDAO.insertar(new InventarioTienda(
                    0, // ID se genera automáticamente
                    vehiculos.get(2).getId(), // HONDA
                    new BigDecimal("18000.00"),
                    new BigDecimal("22000.00"),
                    5
            ));
            inventarioDAO.insertar(new InventarioTienda(
                    0, // ID se genera automáticamente
                    vehiculos.get(3).getId(), // CHEVROLET
                    new BigDecimal("60000.00"),
                    new BigDecimal("70000.00"),
                    8
            ));
            inventarioDAO.insertar(new InventarioTienda(
                    0, // ID se genera automáticamente
                    vehiculos.get(4).getId(), // TOYOTA
                    new BigDecimal("25000.00"),
                    new BigDecimal("30000.00"),
                    6
            ));
        } else {
            System.err.println("No se encontraron suficientes vehículos para vincular al inventario.");
            return;
        }

        // EXPORTAR A XML
        System.out.println("\nExportando vehículos a XML...");
        // SOLO TENDREMOS QUE PASARLE POR PARÁMETRO LA LISTA YA CARGADA Y EL NOMBRE DEL XML DONDE QUEREMOS QUE SE EXPORTE
        ExportadorXML.exportarVehiculosXML(vehiculos, "vehiculos.xml");

        // SERIALIZAMOS EL FICHERO A BINARIO ( MEDIANTE LA INSTANCIA CREADA ANTERIORMENTE )
        System.out.println("\nSerializando vehículos a fichero...");
        Serializador.serializarVehiculos(vehiculos, "vehiculos.dat");

        // MOSTRAMOS EL MENSAJE OFERTAS COCHES
        System.out.println("\nOFERTAS COCHES");

        System.out.println("\nAumentando ofertas en 15 puntos...");
        // DESPUÉS DE LA SIGUIENTE LINEA LA VARIABLE inventarios CONTIENE 5 OBJETOS
        // UNO POR CADA COCHE ( CON SUS DATOS ANTES DEL AUMENTO
        List<InventarioTienda> inventarios = inventarioDAO.leerTodos();
        // CREAMOS UN BUCLE PARA RECORRER EL REGISTRO
        // POR CADA COCHE EN EL INVENTARIO SE HACE LO SIGUIENTE
        for (InventarioTienda i : inventarios) {
            // OBTIENE EL VALOR ACTUAL DEL PORCENTAJE
            // LO INCREMENTA 15 PUNTOS
            // Y CAMBIA EL VALOR EN EL OBJETO ( EN MEMORIA )
            i.setPorcentaxeOferta(i.getPorcentaxeOferta() + 15);
            // GUARDA EL CAMBIO EN LA BASE DE DATOS
            inventarioDAO.actualizar(i);
        }

        System.out.println("\nPrecio actual del Ford Mustang:");
        // OBTIENE EL REGISTRO DE INVENTARIO DE FORD ( USA MISMO Id QUE ANTES )
        // OBTENEMOS FORD SEGÚN EL ID, vehiculos.get(0).getId()
        // BUSCAMOS REGISTRO EN INVENTARIO CON List<InventarioTienda> inventarioFord = inventarioDAO.leerPorVehiculo('ANTERIOR LINEA')
        List<InventarioTienda> inventarioFord = inventarioDAO.leerPorVehiculo(vehiculos.get(0).getId());
        // SI EL FICHERO NO ESTÁ VACÍO
        if (!inventarioFord.isEmpty()) {

            InventarioTienda inv = inventarioFord.get(0);

            // OBTENEMOS PRECIO VENTA
            BigDecimal prezoVenta = inv.getPrezoVenta();

            // OBTENEMOS EL PORCENTAJE ( EL CUAL TIENE +15 PUNTOS SOBRE EL VALOR INICIAL ACTUALMENTE )
            int porcentaxe = inv.getPorcentaxeOferta();

            // CORREGIDO: Añadir precisión y redondeo en la división BigDecimal
            // DESCUENTO = ? , PREZOVENTA ( 30000 ) , PORCENTAXE 25 , DIVIDIR ENTRE 100 ( DESCUENTO )
            // 30000 * 25 / 100
            BigDecimal descuento = prezoVenta.multiply(BigDecimal.valueOf(porcentaxe))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

            // PRECIO FINAL ( ACTUAL ) = 30000 - 7500 = 22500
            BigDecimal precioFinal = prezoVenta.subtract(descuento);
            System.out.printf("   Prezo venta: %.2f€ | Oferta: %d%% | Precio final: %.2f€\n",
                    prezoVenta, porcentaxe, precioFinal);
        } else {
            System.out.println("No se encontró inventario para el Ford Mustang.");
        }

        // ABRE EL FICHERO vehiculos.dat CREADO ANTERIORMENTE
        // LEE EL OBJETO BINARIO QUE CONTIENE UNA List<Vehiculo>
        // LO CONVIERTE DE NUEVO EN UNA LISTA DE OBJETOS DE JAVA Y DEVUELVE LA LISTA
        System.out.println("\nLeyendo vehículos del fichero serializado...");
        List<Vehiculo> vehiculosDeserializados = Deserializador.deserializarVehiculos("vehiculos.dat");

        // CORREGIDO: Verificar si la deserialización fue exitosa antes de continuar
        if (vehiculosDeserializados == null || vehiculosDeserializados.isEmpty()) {
            System.err.println("Error: No se pudieron deserializar los vehículos o la lista está vacía.");
            // Podemos usar los vehículos originales como fallback
            vehiculosDeserializados = vehiculos;
        }

        System.out.println("\nEscribiendo vehículos en fichero de texto...");
        // CREA O SOBRESCRIBE UN FICHERO LLAMADO vehiculos_leidos.txt
        // PRINTWRITER NOS PERMITE ESCRIBIR LÍNEAS DE TEXTO FÁCILMENTE
        try (PrintWriter pw = new PrintWriter(new FileWriter("vehiculos_leidos.txt"))) {
            // ESCRIBIMOS CADA VEHÍCULO
            for (Vehiculo v : vehiculosDeserializados) {
                pw.println(v.toString());
            }
            System.out.println("Fichero de texto generado: vehiculos_leidos.txt");
        } catch (IOException e) {
            System.err.println("Error al escribir fichero de texto: " + e.getMessage());
        }

        System.out.println("\nSimulacro completado con éxito.");
    }
}