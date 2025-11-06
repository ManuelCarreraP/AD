package PrimerTrimestre.Examen;

import java.util.List;
import java.io.*;
import java.util.Collections;

public class Deserializador {
    @SuppressWarnings("unchecked")

    public static List<Animais> deserializarAnimais(String nombreFichero){
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreFichero))){
            List<Animais> animais = (List<Animais>) ois.readObject();
            System.out.println("Animais deserializados desde: " + nombreFichero);
            return animais;

        } catch (IOException e){
            System.err.println("Error de E/S al deserializar: " + e.getMessage());

        } catch (ClassNotFoundException e){
            System.err.println("Clase no encontrada al deserializar (¿cambio animal?): "+ e.getMessage());
        }
        return Collections.emptyList();
    }
}
