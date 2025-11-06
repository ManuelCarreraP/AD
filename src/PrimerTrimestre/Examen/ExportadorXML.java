package PrimerTrimestre.Examen;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.util.List;

public class ExportadorXML {
    public static void exportarAnimaisXML(List<Animais> animais, String nombreFichero){
        try (FileWriter ficheroXML = new FileWriter(nombreFichero)){
            XMLOutputFactory factory = XMLOutputFactory.newInstance();
            XMLStreamWriter writer = factory.createXMLStreamWriter(ficheroXML);

            writer.writeStartDocument("UTF-8", "1.0");
            writer.writeCharacters("\n");
            writer.writeStartElement("zoolóxico");
            writer.writeCharacters("\n");

            for (Animais a : animais){
                writer.writeCharacters("    ");
                writer.writeStartElement("animais");
                writer.writeAttribute("id",String.valueOf(a.getId()));
                writer.writeCharacters("\n");

                writer.writeCharacters("        ");
                writer.writeStartElement("nome");
                writer.writeCharacters(a.getNome());
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("        ");
                writer.writeStartElement("especie");
                writer.writeCharacters(a.getEspecie());
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("        ");
                writer.writeStartElement("cantidade");
                writer.writeCharacters(String.valueOf(a.getCantidade()));
                writer.writeEndElement();
                writer.writeCharacters("\n");


                writer.writeCharacters("    ");
                writer.writeEndElement();
                writer.writeCharacters("\n");
            }

            writer.writeEndElement();
            writer.writeEndDocument();
        } catch (Exception e){
            System.err.println("Error al generar XML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
