package PrimerTrimestre.Examen;

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    /*
    public static void main(String[] args) {

        AnimaisDAO animaisDAO = new AnimaisDAO();

        System.out.println("\nIniciando secuencia");
        animaisDAO.insertar(new Animais("Tigre", "Pantera tigris", 3));
        animaisDAO.insertar(new Animais("Elefante", "Loxodonta africana", 2));
        animaisDAO.insertar(new Animais("Lemur", "Lemur catta", 5));
        animaisDAO.insertar(new Animais("Xirafa", "Giraffa camelopardalis", 4));
        animaisDAO.insertar(new Animais("Oso panda", "Ailuropoda melanoleuca", 2));
        animaisDAO.insertar(new Animais("Hipopotamo", "Hippopotamus amphibius", 3));
        animaisDAO.insertar(new Animais("Leon", "Panthera leo", 6));

        System.out.println("\nLendo a táboa!");
        List<Animais> animais = animaisDAO.leerTodo();

        for (Animais a : animais){
            System.out.println("Id: " + a.getId() + " - Nome: " + a.getNome());
        }

        System.out.println("\nProceso de actualización de táboa!");

        // Leer fichero mod.txt y filtrar animales
        List<String> nombresMod = leerModTxt();
        System.out.println("Animales a modificar desde mod.txt: " + nombresMod);

        List<Animais> animalesFiltrados = animaisDAO.leerPorNomes(nombresMod);
        System.out.println("Animales encontrados para modificar: " + animalesFiltrados.size());

        System.out.println("\nExportando copia de seguridade!");
        Serializador.serializarAnimais(animalesFiltrados, "animais.dat");

        System.out.println("\nCopia de seguridade feita, modificando valores");

        // Triplicar solo los animales filtrados
        for (Animais i : animalesFiltrados){
            int nuevaCantidad = i.getCantidade() * 3;
            System.out.println("Modificando " + i.getNome() + ": " + i.getCantidade() + " -> " + nuevaCantidad);
            i.setCantidade(nuevaCantidad);
            animaisDAO.actualizar(i);
        }

        System.out.println("\nValores modificados");
        List<Animais> animaisActualizados = animaisDAO.leerTodo();
        for (Animais a : animaisActualizados){
            System.out.println("Id: " + a.getId() + " - Nome: " + a.getNome() + " - Cantidade: " + a.getCantidade());
        }

        System.out.println("\nRestaurando valores");

        // Deserializar y restaurar TODOS los animales del backup
        List<Animais> animaisSerializados = Deserializador.deserializarAnimais("animais.dat");

        if (!animaisSerializados.isEmpty()) {
            System.out.println("Restaurando " + animaisSerializados.size() + " animales...");

            for (Animais animalOriginal : animaisSerializados) {
                System.out.println("Animal a restaurar: " + animalOriginal.getNome() + " - Cantidad original: " + animalOriginal.getCantidade());

                // Buscar el animal actual en la BD para obtener su ID actual
                List<Animais> animalesActuales = animaisDAO.leerPorNomes(List.of(animalOriginal.getNome()));
                if (!animalesActuales.isEmpty()) {
                    Animais animalActual = animalesActuales.get(0);
                    animalActual.setCantidade(animalOriginal.getCantidade());
                    animaisDAO.actualizar(animalActual);
                    System.out.println("Animal restaurado: " + animalActual.getNome() + " - Cantidade: " + animalActual.getCantidade());
                } else {
                    System.out.println("No se encontró el animal " + animalOriginal.getNome() + " en la base de datos");
                }
            }
        } else {
            System.out.println("No hay animales para restaurar");
        }

        System.out.println("Valores restaurados, xerando informe");

        // Exportar a XML TODOS los animales restaurados
        if (!animaisSerializados.isEmpty()) {
            ExportadorXML.exportarAnimaisXML(animaisSerializados, "animais.xml");
            System.out.println("Informe XML generado: animais.xml con " + animaisSerializados.size() + " animales");
        } else {
            System.out.println("No se pudo generar el informe XML - no hay datos");
        }

        System.out.println("\nEXAMEN FINALIZADO!!");

    }

    private static List<String> leerModTxt() {
        try {
            return Files.readAllLines(Paths.get("mod.txt"));
        } catch (Exception e) {
            System.err.println("Error al leer mod.txt: " + e.getMessage());
            // Si no encuentra mod.txt, usar lista por defecto
            return List.of("Tigre", "Lemur", "Hipopotamo");
        }
    }
}
*/
}