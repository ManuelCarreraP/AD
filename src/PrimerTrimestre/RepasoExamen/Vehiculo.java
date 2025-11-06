package PrimerTrimestre.RepasoExamen;

import java.io.Serializable;

public class Vehiculo implements Serializable {
    private int ID;
    private String Modelo;
    private String Marca;
    private int Ano;
    private String Descripcion;

    public Vehiculo(int ID, String modelo, String marca, int ano, String descripcion) {
        this.ID = ID;
        Modelo = modelo;
        Marca = marca;
        Ano = ano;
        Descripcion = descripcion;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public int getAno() {
        return Ano;
    }

    public void setAno(int ano) {
        Ano = ano;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    @Override
    public String toString(){
        return String.format("ID: %d | Modelo: %s | Marca: %s | Año: %d | Descripción: %s",
                ID, Modelo, Marca, Ano, Descripcion);
    }
}
