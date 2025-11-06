package PrimerTrimestre.Prueba;

import java.io.*;
import java.util.Collections;
import java.util.List;


public class Deserializador {

    // NECESARIO PORQUE JAVA NO PUEDE VERIFICAR EN TIEMPO DE COMPILACIÓN QUE EL OBJETO LEÍDO ES List<Vehiculo>
    @SuppressWarnings("unchecked")
    // DEVUELVE UNA LISTA
    public static List<Vehiculo> deserializarVehiculos(String nombreFichero) {
        // ABRE EL FICHERO EN MODO LECTURA BINARIA ( ObjectIn.. -> PERMITE LEER OBJETOS EN JAVA, FileInputSream -> ABRE EL FICHERO EN MODO LECTURA BINARIA
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreFichero))) {

            // LEE EL OBJETO DEL FICHERO -> DEBE SER LA LISTA
            List<Vehiculo> vehiculos = (List<Vehiculo>) ois.readObject();

            // DEVUELVE LA DESERIALIZACIÓN EN EL FICHERO INDICADO
            System.out.println("Vehículos deserializados desde: " + nombreFichero);
            return vehiculos;

        } catch (IOException e) {
            System.err.println("Error de E/S al deserializar: " + e.getMessage());

        } catch (ClassNotFoundException e) {
            System.err.println("Clase no encontrada al deserializar (¿cambió Vehiculo?): " + e.getMessage());
        }

        // PARA DEVOLVER UNA LISTA VACÍA INMUTABLE SI FALLA
        return Collections.emptyList();
    }
}
