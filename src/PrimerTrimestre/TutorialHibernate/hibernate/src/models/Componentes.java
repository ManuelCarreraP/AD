package models;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Table;


@Entity
@Table(name = "componentes")
public class Componentes {

    @Id
    @Column(name = "codc")
    private String codc;

    @Column(name = "nomec")
    private String nomec;

    @Column(name = "graxa")
    private int graxa;

    public Componentes() {}

    public Componentes(String codc, String nomec, int graxa) {
        this.codc = codc;
        this.nomec = nomec;
        this.graxa = graxa;
    }

    public String getCodc() {
        return codc;
    }

    public void setCodc(String codc) {
        this.codc = codc;
    }

    public String getNomec() {
        return nomec;
    }

    public void setNomec(String nomec) {
        this.nomec = nomec;
    }

    public int getGraxa() {
        return graxa;
    }

    public void setGraxa(int graxa) {
        this.graxa = graxa;
    }
}
