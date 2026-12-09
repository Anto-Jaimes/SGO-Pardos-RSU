package pe.edu.utp.pardos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que modela la donacion social de excedentes alimentarios en Pardos Chicken (RSU).
 * Mapea dbo.ActaDonacion y asegura el cumplimiento de la Ley Nro 30498 y estandares BPM.
 */
public class ActaDonacion {

    private int idActa;
    private String codigoActa; // ACT-RSU-2026-001
    private int idAlbergue;
    private String nombreAlbergue;
    private int idResponsableTienda;
    private LocalDateTime fechaHoraGeneracion;
    private LocalDateTime fechaHoraEntrega;
    private BigDecimal pesoTotalKg;
    private int racionesEstimadas;
    private BigDecimal temperaturaControl; // >65 C coccion o <4 C abatido
    private String hashFirmaDigital;
    private String estado; // GENERADA, EN_CUSTODIA, RETIRADA, RECEPCIONADA

    public ActaDonacion() {
        this.fechaHoraGeneracion = LocalDateTime.now();
        this.estado = "GENERADA";
    }

    public int getIdActa() { return idActa; }
    public void setIdActa(int idActa) { this.idActa = idActa; }

    public String getCodigoActa() { return codigoActa; }
    public void setCodigoActa(String codigoActa) { this.codigoActa = codigoActa; }

    public int getIdAlbergue() { return idAlbergue; }
    public void setIdAlbergue(int idAlbergue) { this.idAlbergue = idAlbergue; }

    public String getNombreAlbergue() { return nombreAlbergue; }
    public void setNombreAlbergue(String nombreAlbergue) { this.nombreAlbergue = nombreAlbergue; }

    public int getIdResponsableTienda() { return idResponsableTienda; }
    public void setIdResponsableTienda(int idResponsableTienda) { this.idResponsableTienda = idResponsableTienda; }

    public LocalDateTime getFechaHoraGeneracion() { return fechaHoraGeneracion; }
    public void setFechaHoraGeneracion(LocalDateTime fechaHoraGeneracion) { this.fechaHoraGeneracion = fechaHoraGeneracion; }

    public LocalDateTime getFechaHoraEntrega() { return fechaHoraEntrega; }
    public void setFechaHoraEntrega(LocalDateTime fechaHoraEntrega) { this.fechaHoraEntrega = fechaHoraEntrega; }

    public BigDecimal getPesoTotalKg() { return pesoTotalKg; }
    public void setPesoTotalKg(BigDecimal pesoTotalKg) { this.pesoTotalKg = pesoTotalKg; }

    public int getRacionesEstimadas() { return racionesEstimadas; }
    public void setRacionesEstimadas(int racionesEstimadas) { this.racionesEstimadas = racionesEstimadas; }

    public BigDecimal getTemperaturaControl() { return temperaturaControl; }
    public void setTemperaturaControl(BigDecimal temperaturaControl) { this.temperaturaControl = temperaturaControl; }

    public String getHashFirmaDigital() { return hashFirmaDigital; }
    public void setHashFirmaDigital(String hashFirmaDigital) { this.hashFirmaDigital = hashFirmaDigital; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
