package PrimerTrimestre.Hibernate.Model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "pokedex")
public class PokedexModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "peso")
    private double peso;

    @Column(name = "misc")
    private String misc;

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getMisc() {
        return misc;
    }

    public void setMisc(String misc) {
        this.misc = misc;
    }

    public String toString(){
        return "Id: "+getId()+ " Nome: "+ getNome()+ " Peso: "+ getPeso() + " Misc: "+ getMisc();
    }
}