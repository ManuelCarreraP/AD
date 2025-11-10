package PrimerTrimestre.Hibernate.Model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "pokemon")
public class PokemonModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "nacemento")
    @Temporal(TemporalType.DATE)
    private Date nacemento;

    @ManyToOne
    @JoinColumn(name = "pokedexentry")
    private PokedexModel pokedexentry;

    @ManyToOne
    @JoinColumn(name = "adestrador")
    private AdestradorModel adestrador;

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

    public Date getNacemento() {
        return nacemento;
    }

    public void setNacemento(Date nacemento) {
        this.nacemento = nacemento;
    }

    public PokedexModel getPokedexentry() {
        return pokedexentry;
    }

    public void setPokedexentry(PokedexModel pokedexentry) {
        this.pokedexentry = pokedexentry;
    }

    public AdestradorModel getAdestrador() {
        return adestrador;
    }

    public void setAdestrador(AdestradorModel adestrador) {
        this.adestrador = adestrador;
    }

    public String toString(){
        return "Id: "+ getId()+ " Nome: "+ getNome()+ " Nacemento: "+ getNacemento()+
                " PokedexEntry: "+ (getPokedexentry() != null ? getPokedexentry().getId() : "null") +
                " Adestrador: "+ (getAdestrador() != null ? getAdestrador().getId() : "null");
    }
}