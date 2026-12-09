package pe.edu.utp.pardos.service.impl;

import pe.edu.utp.pardos.dao.IActaDonacionDAO;
import pe.edu.utp.pardos.dao.impl.ActaDonacionDAOImpl;
import pe.edu.utp.pardos.model.entity.ActaDonacion;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 * Servicio de Negocio para el Modulo de Responsabilidad Social Universitaria (RSU).
 * Valida inocuidad alimentaria y certificacion sanitaria de donaciones.
 */
public class DonacionRSUServiceImpl {

    private final IActaDonacionDAO actaDonacionDAO;

    public DonacionRSUServiceImpl() {
        this.actaDonacionDAO = new ActaDonacionDAOImpl();
    }

    /**
     * Valida temperaturas de seguridad sanitaria (Ley 30498 y BPM).
     * Temperatura > 65 C en caliente o < 4 C en abatimiento frio.
     */
    public boolean validarInocuidadTermica(BigDecimal temperatura, boolean esComidaCaliente) {
        if (temperatura == null) return false;
        if (esComidaCaliente) {
            return temperatura.compareTo(new BigDecimal("65.0")) >= 0;
        } else {
            return temperatura.compareTo(new BigDecimal("4.0")) <= 0;
        }
    }

    /**
     * Genera un codigo hash SHA-256 para firmar digitalmente el acta de donacion.
     */
    public String generarHashFirmaDigital(String codigoActa, BigDecimal pesoKg, int raciones) {
        try {
            String payload = codigoActa + "|" + pesoKg + "|" + raciones + "|" + LocalDateTime.now();
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedHash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error en algoritmo de cifrado SHA-256", e);
        }
    }

    public int procesarNuevaDonacion(ActaDonacion acta, boolean esCaliente) throws SQLException {
        if (!validarInocuidadTermica(acta.getTemperaturaControl(), esCaliente)) {
            throw new IllegalArgumentException("Alerta Sanitaria: La temperatura registrada (" 
                + acta.getTemperaturaControl() + " C) no cumple con el rango de inocuidad BPM.");
        }
        acta.setHashFirmaDigital(generarHashFirmaDigital(acta.getCodigoActa(), acta.getPesoTotalKg(), acta.getRacionesEstimadas()));
        return actaDonacionDAO.registrarActaDigital(acta);
    }
}
