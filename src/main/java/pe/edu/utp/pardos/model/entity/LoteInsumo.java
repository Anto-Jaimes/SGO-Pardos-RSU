package pe.edu.utp.pardos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad que modela un lote de insumo en almacen central o tienda.
 * Administrado estrictamente bajo politica FEFO (First Expired, First Out).
 * Mapea dbo.LoteInsumo.
 */
public class LoteInsumo {

    private int idLote;
    private int idInsumo;
    private String nombreInsumo;
    private int idProveedor;
    private String nroLote;
    private String guiaRemision;
    private LocalDateTime fechaIngreso;
    private LocalDate fechaVencimiento;
    private BigDecimal cantidadInicial;
    private BigDecimal stockActual;
    private BigDecimal temperaturaIngreso;
    private String estado; // En Stock, Agotado, Merma, Donacion

    public LoteInsumo() {}

    // Getters y Setters
    public int getIdLote() { return idLote; }
    public void setIdLote(int idLote) { this.idLote = idLote; }

    public int getIdInsumo() { return idInsumo; }
    public void setIdInsumo(int idInsumo) { this.idInsumo = idInsumo; }

    public String getNombreInsumo() { return nombreInsumo; }
    public void setNombreInsumo(String nombreInsumo) { this.nombreInsumo = nombreInsumo; }

    public int getIdProveedor() { return idProveedor; }
    public void setIdProveedor(int idProveedor) { this.idProveedor = idProveedor; }

    public String getNroLote() { return nroLote; }
    public void setNroLote(String nroLote) { this.nroLote = nroLote; }

    public String getGuiaRemision() { return guiaRemision; }
    public void setGuiaRemision(String guiaRemision) { this.guiaRemision = guiaRemision; }

    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDateTime fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public BigDecimal getCantidadInicial() { return cantidadInicial; }
    public void setCantidadInicial(BigDecimal cantidadInicial) { this.cantidadInicial = cantidadInicial; }

    public BigDecimal getStockActual() { return stockActual; }
    public void setStockActual(BigDecimal stockActual) { this.stockActual = stockActual; }

    public BigDecimal getTemperaturaIngreso() { return temperaturaIngreso; }
    public void setTemperaturaIngreso(BigDecimal temperaturaIngreso) { this.temperaturaIngreso = temperaturaIngreso; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
