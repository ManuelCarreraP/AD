package PrimerTrimestre.Hibernate.Parte3;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "pokemon")
public class Pokemon implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome", nullable = false, length = 50)
    private String nome;

    @Column(name = "nacemento")
    @Temporal(TemporalType.DATE)
    private Date nacemento;

    @ManyToOne
    @JoinColumn(name = "pokedexentry")
    private Pokedex pokedexEntry;

    @ManyToOne
    @JoinColumn(name = "adestrador")
    private Adestrador adestrador;

    // Constructores
    public Pokemon() {}

    public Pokemon(String nome, Date nacemento, Pokedex pokedexEntry, Adestrador adestrador) {
        this.nome = nome;
        this.nacemento = nacemento;
        this.pokedexEntry = pokedexEntry;
        this.adestrador = adestrador;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Date getNacemento() { return nacemento; }
    public void setNacemento(Date nacemento) { this.nacemento = nacemento; }

    public Pokedex getPokedexEntry() { return pokedexEntry; }
    public void setPokedexEntry(Pokedex pokedexEntry) { this.pokedexEntry = pokedexEntry; }

    public Adestrador getAdestrador() { return adestrador; }
    public void setAdestrador(Adestrador adestrador) { this.adestrador = adestrador; }

    @Override
    public String toString() {
        return "Pokemon{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", nacemento=" + nacemento +
                ", pokedexEntry=" + (pokedexEntry != null ? pokedexEntry.getId() : "null") +
                ", adestrador=" + (adestrador != null ? adestrador.getId() : "null") +
                '}';
    }
}
