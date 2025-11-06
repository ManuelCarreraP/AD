package PrimerTrimestre.RepasoExamen;

import java.awt.*;
import java.io.Serializable;
import java.math.BigDecimal;

public class InventarioTienda implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int idVehiculo;
    private BigDecimal prezoMayorista;
    private BigDecimal prezoVenta;
    private int porcentaxeOferta;

    public InventarioTienda(int id, int porcentaxeOferta, BigDecimal prezoVenta, BigDecimal prezoMayorista, int idVehiculo) {
        this.id = id;
        this.porcentaxeOferta = porcentaxeOferta;
        this.prezoVenta = prezoVenta;
        this.prezoMayorista = prezoMayorista;
        this.idVehiculo = idVehiculo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPorcentaxeOferta() {
        return porcentaxeOferta;
    }

    public void setPorcentaxeOferta(int porcentaxeOferta) {
        this.porcentaxeOferta = porcentaxeOferta;
    }

    public BigDecimal getPrezoVenta() {
        return prezoVenta;
    }

    public void setPrezoVenta(BigDecimal prezoVenta) {
        this.prezoVenta = prezoVenta;
    }

    public BigDecimal getPrezoMayorista() {
        return prezoMayorista;
    }

    public void setPrezoMayorista(BigDecimal prezoMayorista) {
        this.prezoMayorista = prezoMayorista;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String toString() {
        return "ID=" + id + ", VehiculoID=" + idVehiculo + ", Venta=" + prezoVenta + ", Oferta=" + porcentaxeOferta + "%";
    }
}