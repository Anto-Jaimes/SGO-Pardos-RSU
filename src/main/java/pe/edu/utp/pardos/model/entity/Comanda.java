package pe.edu.utp.pardos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad del Dominio que representa una Comanda de consumo en Pardos Chicken.
 * Mapea la tabla dbo.Comanda del modelo fisico de datos.
 */
public class Comanda {

    private int idComanda;
    private int idMesa;
    private int idMozo;
    private LocalDateTime fechaHora;
    private String tipoAtencion; // SALON, DELIVERY, TAKEAWAY
    private String estado;       // REGISTRADA, EN_COCINA, LISTA, ENTREGADA, PAGADA, ANULADA
    private BigDecimal total;
    private List<DetalleComanda> detalles;

    public Comanda() {
        this.detalles = new ArrayList<>();
        this.fechaHora = LocalDateTime.now();
        this.estado = "REGISTRADA";
        this.total = BigDecimal.ZERO;
    }

    public Comanda(int idMesa, int idMozo, String tipoAtencion) {
        this();
        this.idMesa = idMesa;
        this.idMozo = idMozo;
        this.tipoAtencion = tipoAtencion;
    }

    public void addDetalle(DetalleComanda detalle) {
        this.detalles.add(detalle);
        calcularTotal();
    }

    public void calcularTotal() {
        this.total = this.detalles.stream()
            .map(DetalleComanda::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Getters y Setters
    public int getIdComanda() { return idComanda; }
    public void setIdComanda(int idComanda) { this.idComanda = idComanda; }

    public int getIdMesa() { return idMesa; }
    public void setIdMesa(int idMesa) { this.idMesa = idMesa; }

    public int getIdMozo() { return idMozo; }
    public void setIdMozo(int idMozo) { this.idMozo = idMozo; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getTipoAtencion() { return tipoAtencion; }
    public void setTipoAtencion(String tipoAtencion) { this.tipoAtencion = tipoAtencion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public List<DetalleComanda> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleComanda> detalles) { 
        this.detalles = detalles;
        calcularTotal();
    }
}
