package PrimerTrimestre.Examen;

import java.util.List;

public class Main {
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

        System.out.println("NO SE ACCEDER AL FICHERO");

        System.out.println("\nExportando copia de seguridade!");
        Serializador.serializarAnimais(animais,"animais.dat");
        System.out.println("\nCopia de seguridade feita, modificando valores");

        for (Animais i : animais){
            i.setCantidade((i.getCantidade()*3));
            animaisDAO.actualizar(i);
        }


        System.out.println("\nValores modificados");

        for (Animais a : animais){
            System.out.println("Id: " + a.getId() + " - Nome: " + a.getNome() + " - Cantidade: " + a.getCantidade());
        }

        System.out.println("\nRestaurando valores");

        Deserializador.deserializarAnimais("animais.dat");

        System.out.println("Valor restaurado, xerando informe");

        ExportadorXML.exportarAnimaisXML(animais, "animais.xml");

        System.out.println("\nEXAMEN FINALIZADO!!");

    }
}
