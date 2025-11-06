package PrimerTrimestre.Prueba;

import java.math.BigDecimal;

public class InventarioTienda {
    // CLAVE PRIMARIA AUTOGENERADA
    private int id;
    // CLAVE FORÁNEA
    private int idVehiculo;
    private BigDecimal prezoMayorista;
    private BigDecimal prezoVenta;
    private int porcentaxeOferta;


    // DOS CONSTRUCTORES, UNO CON ID PARA LEER LA BASE DE DATOS ( SELECT ) Y OTRO VACÍO

    // PARA INSERTAR SIN EL CONSTRUCTOR "sin id" ->

    // InventarioTienda inv = new InventarioTienda(); // CONSTRUCTOR VACÍO
    // inv.setIdVehiculo(idVehiculo);
    // inv.setPrezoMayorista(mayorista);
    // inv.setPrezoVenta(venta);
    // inv.setPorcentaxeOferta(oferta);
    // el 'id' se queda en 0 (no importa, porque la BD lo genera)

    public InventarioTienda(){}

    public InventarioTienda(int id, int idVehiculo, BigDecimal prezoMayorista, BigDecimal prezoVenta, int porcentaxeOferta) {
        this.id = id;
        this.idVehiculo = idVehiculo;
        this.prezoMayorista = prezoMayorista;
        this.prezoVenta = prezoVenta;
        this.porcentaxeOferta = porcentaxeOferta;
    }



    // GETTERS Y SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public BigDecimal getPrezoMayorista() { return prezoMayorista; }
    public void setPrezoMayorista(BigDecimal prezoMayorista) { this.prezoMayorista = prezoMayorista; }

    public BigDecimal getPrezoVenta() { return prezoVenta; }
    public void setPrezoVenta(BigDecimal prezoVenta) { this.prezoVenta = prezoVenta; }

    public int getPorcentaxeOferta() { return porcentaxeOferta; }
    public void setPorcentaxeOferta(int porcentaxeOferta) { this.porcentaxeOferta = porcentaxeOferta; }

    @Override
    public String toString() {
        return "InventarioTenda [id=" + id + ", idVehiculo=" + idVehiculo +
                ", prezoMayorista=" + prezoMayorista +
                ", prezoVenta=" + prezoVenta +
                ", porcentaxeOferta=" + porcentaxeOferta + "]";
    }
}