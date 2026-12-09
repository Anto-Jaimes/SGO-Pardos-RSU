package pe.edu.utp.pardos.dao.impl;

import pe.edu.utp.pardos.config.DatabaseConnectionFactory;
import pe.edu.utp.pardos.dao.IActaDonacionDAO;
import pe.edu.utp.pardos.model.entity.ActaDonacion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion DAO para la gestion de donaciones a albergues (Modulo RSU).
 */
public class ActaDonacionDAOImpl implements IActaDonacionDAO {

    private final DatabaseConnectionFactory connectionFactory;

    public ActaDonacionDAOImpl() {
        this.connectionFactory = DatabaseConnectionFactory.getInstance();
    }

    @Override
    public int registrarActaDigital(ActaDonacion acta) throws SQLException {
        String sql = "INSERT INTO dbo.ActaDonacion (codigoActa, idAlbergue, idResponsableTienda, "
                   + "fechaHoraGeneracion, pesoTotalKg, racionesEstimadas, temperaturaControl, hashFirmaDigital, estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, acta.getCodigoActa());
            ps.setInt(2, acta.getIdAlbergue());
            ps.setInt(3, acta.getIdResponsableTienda());
            ps.setTimestamp(4, Timestamp.valueOf(acta.getFechaHoraGeneracion()));
            ps.setBigDecimal(5, acta.getPesoTotalKg());
            ps.setInt(6, acta.getRacionesEstimadas());
            ps.setBigDecimal(7, acta.getTemperaturaControl());
            ps.setString(8, acta.getHashFirmaDigital());
            ps.setString(9, acta.getEstado());

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);
                    acta.setIdActa(idGenerado);
                    return idGenerado;
                }
            }
        }
        return 0;
    }

    @Override
    public ActaDonacion buscarPorCodigo(String codigoActa) throws SQLException {
        String sql = "SELECT idActa, codigoActa, idAlbergue, idResponsableTienda, fechaHoraGeneracion, "
                   + "fechaHoraEntrega, pesoTotalKg, racionesEstimadas, temperaturaControl, hashFirmaDigital, estado "
                   + "FROM dbo.ActaDonacion WHERE codigoActa = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoActa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ActaDonacion a = new ActaDonacion();
                    a.setIdActa(rs.getInt("idActa"));
                    a.setCodigoActa(rs.getString("codigoActa"));
                    a.setIdAlbergue(rs.getInt("idAlbergue"));
                    a.setIdResponsableTienda(rs.getInt("idResponsableTienda"));
                    a.setFechaHoraGeneracion(rs.getTimestamp("fechaHoraGeneracion").toLocalDateTime());
                    if (rs.getTimestamp("fechaHoraEntrega") != null) {
                        a.setFechaHoraEntrega(rs.getTimestamp("fechaHoraEntrega").toLocalDateTime());
                    }
                    a.setPesoTotalKg(rs.getBigDecimal("pesoTotalKg"));
                    a.setRacionesEstimadas(rs.getInt("racionesEstimadas"));
                    a.setTemperaturaControl(rs.getBigDecimal("temperaturaControl"));
                    a.setHashFirmaDigital(rs.getString("hashFirmaDigital"));
                    a.setEstado(rs.getString("estado"));
                    return a;
                }
            }
        }
        return null;
    }

    @Override
    public boolean firmarRecepcionAlbergue(int idActa, String hashFirma) throws SQLException {
        String sql = "UPDATE dbo.ActaDonacion SET estado = 'RECEPCIONADA', fechaHoraEntrega = SYSDATETIME(), "
                   + "hashFirmaDigital = ? WHERE idActa = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hashFirma);
            ps.setInt(2, idActa);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<ActaDonacion> listarActasHistoricas() throws SQLException {
        List<ActaDonacion> lista = new ArrayList<>();
        String sql = "SELECT idActa, codigoActa, idAlbergue, pesoTotalKg, racionesEstimadas, fechaHoraGeneracion, estado "
                   + "FROM dbo.ActaDonacion ORDER BY fechaHoraGeneracion DESC";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ActaDonacion a = new ActaDonacion();
                a.setIdActa(rs.getInt("idActa"));
                a.setCodigoActa(rs.getString("codigoActa"));
                a.setIdAlbergue(rs.getInt("idAlbergue"));
                a.setPesoTotalKg(rs.getBigDecimal("pesoTotalKg"));
                a.setRacionesEstimadas(rs.getInt("racionesEstimadas"));
                a.setFechaHoraGeneracion(rs.getTimestamp("fechaHoraGeneracion").toLocalDateTime());
                a.setEstado(rs.getString("estado"));
                lista.add(a);
            }
        }
        return lista;
    }
}
