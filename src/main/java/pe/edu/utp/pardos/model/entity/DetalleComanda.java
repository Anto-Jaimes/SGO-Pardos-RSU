package pe.edu.utp.pardos.model.entity;

import java.math.BigDecimal;

/**
 * Entidad que representa una linea de pedido de la comanda.
 * Mapea dbo.DetalleComanda.
 */
public class DetalleComanda {

    private int idDetalle;
    private int idComanda;
    private int idPlato;
    private String nombrePlato;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private String observaciones;
    private String estadoItem; // EN_COLA, COCINANDO, LISTO

    public DetalleComanda() {
        this.estadoItem = "EN_COLA";
    }

    public DetalleComanda(int idPlato, String nombrePlato, int cantidad, BigDecimal precioUnitario, String observaciones) {
        this.idPlato = idPlato;
        this.nombrePlato = nombrePlato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.observaciones = observaciones;
        this.subtotal = precioUnitario.multiply(new BigDecimal(cantidad));
        this.estadoItem = "EN_COLA";
    }

    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public int getIdComanda() { return idComanda; }
    public void setIdComanda(int idComanda) { this.idComanda = idComanda; }

    public int getIdPlato() { return idPlato; }
    public void setIdPlato(int idPlato) { this.idPlato = idPlato; }

    public String getNombrePlato() { return nombrePlato; }
    public void setNombrePlato(String nombrePlato) { this.nombrePlato = nombrePlato; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad;
        if (this.precioUnitario != null) {
            this.subtotal = this.precioUnitario.multiply(new BigDecimal(cantidad));
        }
    }

    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { 
        this.precioUnitario = precioUnitario;
        if (this.cantidad > 0) {
            this.subtotal = precioUnitario.multiply(new BigDecimal(cantidad));
        }
    }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getEstadoItem() { return estadoItem; }
    public void setEstadoItem(String estadoItem) { this.estadoItem = estadoItem; }
}
