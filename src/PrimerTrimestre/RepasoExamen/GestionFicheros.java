package PrimerTrimestre.RepasoExamen;

import java.io.*;
import java.util.List;

// IMPORTS OBLIGATORIOS para el DOM XML
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class GestionFicheros {

    // Constantes de archivo
    private static final String FICHERO_SERIALIZACION = "vehiculos.ser";
    private static final String FICHERO_XML = "vehiculos.xml";

    // -------------------------------------------------------------------
    // --- 1. SERIALIZACIÓN (Método 1) ---
    // -------------------------------------------------------------------
    public static void serializarVehiculos(List<Vehiculo> vehiculos) {
        System.out.println("Iniciando la serealizacion");

        try (FileOutputStream fos = new FileOutputStream(FICHERO_SERIALIZACION);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(vehiculos);
            System.out.println("Serializacion completa");

        } catch (IOException e) {
            System.out.println("error");
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------------
    // --- 2. DESERIALIZACIÓN (Método 2) ---
    // -------------------------------------------------------------------
    public static List<Vehiculo> deserializarVehiculo() {
        System.out.println("Iniciando deserialozacion");
        List<Vehiculo> vehiculos = null;

        try (FileInputStream fis = new FileInputStream(FICHERO_SERIALIZACION);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            vehiculos = (List<Vehiculo>) ois.readObject();
            System.out.println("deserializacion completada");

        } catch (IOException e) {
            System.out.println("error");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return vehiculos; // <--- El return va aquí
    } // <--- El método deserializarVehiculo termina aquí.


    // -------------------------------------------------------------------
    // --- 3. EXPORTACIÓN A XML (Método 3) ---
    // -------------------------------------------------------------------
    public static void exportarVehiculosAXml(List<Vehiculo> vehiculos) {
        System.out.println("-> Iniciando exportación a XML en " + FICHERO_XML);

        try {
            // 1. Configuración del documento
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();

            // 2. Creación del elemento raíz <Vehiculos>
            Element rootElement = doc.createElement("Vehiculos");
            doc.appendChild(rootElement);

            // 3. Iteración sobre la lista de objetos
            for (Vehiculo v : vehiculos) {
                Element vehiculoElement = doc.createElement("Vehiculo");
                rootElement.appendChild(vehiculoElement);

                // Creación de elementos hijos
                createElementAndAppend(doc, vehiculoElement, "Id", String.valueOf(v.getID()));
                createElementAndAppend(doc, vehiculoElement, "Modelo", v.getModelo());
                createElementAndAppend(doc, vehiculoElement, "Marca", v.getMarca());
                createElementAndAppend(doc, vehiculoElement, "Ano", String.valueOf(v.getAno()));
                createElementAndAppend(doc, vehiculoElement, "Descripcion", v.getDescripcion());
            }

            // 4. Transformación del Documento DOM a un fichero XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(FICHERO_XML));

            transformer.transform(source, result);

            System.out.println("-> Exportación a XML completada con éxito.");

        } catch (ParserConfigurationException e) {
            System.err.println("Error de configuración del parser XML: " + e.getMessage());
        } catch (TransformerException e) {
            System.err.println("Error al transformar a fichero XML: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado al exportar XML: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------
    // --- 4. FUNCIÓN AUXILIAR (Método 4) ---
    // -------------------------------------------------------------------
    private static void createElementAndAppend(Document doc, Element parent, String tagName, String value) {
        Element element = doc.createElement(tagName);
        element.appendChild(doc.createTextNode(value));
        parent.appendChild(element);
    }
}
