package PrimerTrimestre.Examen;

import java.io.Serializable;

public class Animais implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String  nome;
    private String especie;
    private int cantidade;

    public Animais(){}

    public Animais(String nome, String especie, int cantidade){
        this.nome = nome;
        this.especie = especie;
        this.cantidade = cantidade;
    }

    public int getId(){return id;}
    public void setId(int id){this.id = id;}

    public String getNome(){return nome;}
    public void setNome(String nome){this.nome = nome;}

    public String getEspecie(){return especie;}
    public void setEspecie(String especie){this.especie = especie;}

    public int getCantidade(){return cantidade;}
    public void setCantidade(int cantidade){this.cantidade = cantidade;}


    @Override
    public String toString(){
        return "Animal [id= " + id + ", nome= " + nome + ", especie= " + especie + ", cantidade= " + cantidade + "]";
    }
}
