package PrimerTrimestre.Prueba;

// API StAX ( XMLStreamWritter )
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.util.List;

public class ExportadorXML {

    // CREAMOS LA LISTA VEHICULOS - VIENE DE LA PROPIA BASE DE DATOS
    public static void exportarVehiculosXML(List<Vehiculo> vehiculos, String nombreFichero) {

        // MENSAJE DE AVISO
        System.out.println("\n EXPORTANDO VEHÍCULOS A XML...\n");

        // ABRIMOS O CREAMOS UN FICHERO CON FileWritter
        try (FileWriter ficheroXML = new FileWriter(nombreFichero)) {
            // CREAMOS EL ESCRITOR XML, PRIMERO LA FÁBRICA ESTANDAR DE ESCRITORES
            XMLOutputFactory factory = XMLOutputFactory.newInstance();
            // AHORA EL ESCRITOR QUE USARÁ FILEWRITTER PARA GUARDAR EL XML
            XMLStreamWriter writer = factory.createXMLStreamWriter(ficheroXML);

            // ESCRIBIR LA DECLARACIÓN XML
            writer.writeStartDocument("UTF-8", "1.0");
            writer.writeCharacters("\n");

            // ABRIMOS EL ELEMENTO RAÍZ
            writer.writeStartElement("vehiculos");
            writer.writeCharacters("\n");

            // BUCLE PARA CADA VEHÍCULO - RECORRE CADA VEHÍCULO DE LA LISTA
            for (Vehiculo v : vehiculos) {
                // ESCRIBIMOS DOS ESPACIOS PARA LA INDENTACIÓN
                writer.writeCharacters("  ");
                // ESCRIBIMOS EL ELEMENTO VEHÍCULO
                writer.writeStartElement("vehiculo");
                // AÑADE EL ATRIBUTO 'id', getId ES int ASÍ QUE SE CONVIERTE EN A STRING CON String.valueOf()
                writer.writeAttribute("id", String.valueOf(v.getId()));
                writer.writeCharacters("\n");

                // MISMO PROCESO PARA EL RESTO DE FILAS
                writer.writeCharacters("    ");
                writer.writeStartElement("modelo");
                writer.writeCharacters(v.getModelo());
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("    ");
                writer.writeStartElement("marca");
                writer.writeCharacters(v.getMarca());
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("    ");
                writer.writeStartElement("ano");
                writer.writeCharacters(String.valueOf(v.getAno()));
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("    ");
                writer.writeStartElement("descripcion");
                writer.writeCharacters(v.getDescripcion());
                writer.writeEndElement();
                writer.writeCharacters("\n");

                writer.writeCharacters("  ");
                // CERRAMOS EL ELEMENTO vehículo
                writer.writeEndElement();
                writer.writeCharacters("\n");
            }
            // CERRAMOS EL ELEMENTO vehículos
            writer.writeEndElement();
            // INDICAMOS QUE SE FINALIZA EL XML
            writer.writeEndDocument();
            // CERRAMOS EL ESCRITOR
            writer.close();

            System.out.println("XML generado: " + nombreFichero);

        } catch (Exception e) {
            System.err.println("Error al generar XML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
