package PrimerTrimestre.Examen;

import java.io.*;
import java.util.List;

public class Serializador {

    public static boolean serializarAnimais(List<Animais> animais, String nombreFichero) {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreFichero))) {

            oos.writeObject(animais);
            System.out.println("Animais serializados en: " + nombreFichero);
            return true;

        } catch (IOException e) {
            System.err.println("Error al serializar animais: " + e.getMessage());
            return false;
        }
    }
}
