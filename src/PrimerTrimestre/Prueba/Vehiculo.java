package PrimerTrimestre.Prueba;

public class Vehiculo {

    // ATRIBUTOS DE LA TABLA
    private int id;
    private String modelo;
    private String marca;
    private int ano;
    private String descripcion;

    // CONSTRUCTOR VACÍO NECESARIO PARA FRAMEWORKS Y PARA LEER DATOS DE LA BD Y COMPLETARLOS POCO A POCO
    public Vehiculo() {}

    // CONSTRUCTOR DE LA CLASE SIN ID YA QUE LA BASE DE DATOS LO GENERA AUTOMÁTICAMENTE
    // EJEMPLO DE USO : Vehiculo v = new Vehiculo("Mustang", "Ford", 2021, "Deportivos americanos icónicos.");
    public Vehiculo(String modelo, String marca, int ano, String descripcion) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.descripcion = descripcion;
    }


    // GETTERS Y SETTERS QUE NOS PERMITAN ACCEDER Y MODIFICAR LOS ATRIBUTOS DESDE OTRAS CLASES
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }


    // MÉTODO PARA IMPRIMIR EL OBJETO FACILMENTE : "System.out.println(miVehiculo);"
    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", modelo=" + modelo + ", marca=" + marca +
                ", ano=" + ano + ", descripcion=" + descripcion + "]";
    }
}

