package PrimerTrimestre.Prueba;

import java.io.*; // NECESARIO PARA ObjectOutputStream,FileOutputStream...
import java.util.List; // TRABAJAR CON LISTAS


public class Serializador {

    // LISTA DE COCHES A GUARDAR -> lista de coches a guardar - vehiculos, vehiculos.dat
    public static boolean serializarVehiculos(List<Vehiculo> vehiculos, String nombreFichero) {

        // OBJECT OUTPUT ENVUELVE EL FLUJO PARA PODER ESCRIBIR OBJETOS, FILEOUTPUT VA A CREAR O ABRIR EL FICHERO EN MODO ESCRITURA BINARIA
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreFichero))) {

            // ESCRIBE TODA LA LISTA COMO UN SOLO OBJETO EN EL FICHERO
            oos.writeObject(vehiculos);
            System.out.println("Vehículos serializados en: " + nombreFichero);
            return true;

        } catch (IOException e) {
            System.err.println("Error al serializar vehículos: " + e.getMessage());
            return false;
        }
    }
}
