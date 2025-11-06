package models;

import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ComposicionPK implements Serializable {

    private String codp;
    private String codc;

    public ComposicionPK() {
    }

    public ComposicionPK(String codp, String codc) {
        this.codp = codp;
        this.codc = codc;
    }

    public String getCodp() {
        return codp;
    }

    public void setCodp(String codp) {
        this.codp = codp;
    }

    public String getCodc() {
        return codc;
    }

    public void setCodc(String codc) {
        this.codc = codc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ComposicionPK that = (ComposicionPK) o;
        return codp.equals(that.codp) && codc.equals(that.codc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codp, codc);
    }
}
