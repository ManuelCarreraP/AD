package models;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "composicion")
public class Composicion {

    @EmbeddedId
    private ComposicionPK id;

    private int peso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codc", insertable = false, updatable = false)
    private Componentes componentes;

    public Composicion() {
    }

    public Composicion(ComposicionPK id, int peso) {
        this.id = id;
        this.peso = peso;
    }

    public ComposicionPK getId() {
        return id;
    }

    public void setId(ComposicionPK id) {
        this.id = id;
    }

    public String getCodp() {
        return id.getCodp();
    }

    public String getCodc() {
        return id.getCodc();
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public Componentes getComponentes() {
        return componentes;
    }

    public void setComponentes(Componentes componentes) {
        this.componentes = componentes;
    }
}
