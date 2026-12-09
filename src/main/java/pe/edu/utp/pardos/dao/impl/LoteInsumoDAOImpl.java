package pe.edu.utp.pardos.dao.impl;

import pe.edu.utp.pardos.config.DatabaseConnectionFactory;
import pe.edu.utp.pardos.dao.ILoteInsumoDAO;
import pe.edu.utp.pardos.model.entity.LoteInsumo;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion DAO para la gestion de lotes segun regla FEFO (First Expired, First Out).
 */
public class LoteInsumoDAOImpl implements ILoteInsumoDAO {

    private final DatabaseConnectionFactory connectionFactory;

    public LoteInsumoDAOImpl() {
        this.connectionFactory = DatabaseConnectionFactory.getInstance();
    }

    @Override
    public List<LoteInsumo> buscarLotesFEFOPorInsumo(int idInsumo) throws SQLException {
        List<LoteInsumo> lotes = new ArrayList<>();
        // Indice IX_Lote_FEFO ordenado por fechaVencimiento ASC
        String sql = "SELECT idLote, idInsumo, idProveedor, nroLote, guiaRemision, fechaIngreso, "
                   + "fechaVencimiento, cantidadInicial, stockActual, temperaturaIngreso, estado "
                   + "FROM dbo.LoteInsumo "
                   + "WHERE idInsumo = ? AND stockActual > 0 AND estado = 'En Stock' "
                   + "ORDER BY fechaVencimiento ASC";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInsumo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LoteInsumo lote = new LoteInsumo();
                    lote.setIdLote(rs.getInt("idLote"));
                    lote.setIdInsumo(rs.getInt("idInsumo"));
                    lote.setIdProveedor(rs.getInt("idProveedor"));
                    lote.setNroLote(rs.getString("nroLote"));
                    lote.setGuiaRemision(rs.getString("guiaRemision"));
                    lote.setFechaIngreso(rs.getTimestamp("fechaIngreso").toLocalDateTime());
                    lote.setFechaVencimiento(rs.getDate("fechaVencimiento").toLocalDate());
                    lote.setCantidadInicial(rs.getBigDecimal("cantidadInicial"));
                    lote.setStockActual(rs.getBigDecimal("stockActual"));
                    lote.setTemperaturaIngreso(rs.getBigDecimal("temperaturaIngreso"));
                    lote.setEstado(rs.getString("estado"));
                    lotes.add(lote);
                }
            }
        }
        return lotes;
    }

    @Override
    public boolean descontarStockLote(int idLote, BigDecimal cantidadConsumida) throws SQLException {
        String sql = "UPDATE dbo.LoteInsumo SET stockActual = stockActual - ?, "
                   + "estado = CASE WHEN stockActual - ? = 0 THEN 'Agotado' ELSE estado END "
                   + "WHERE idLote = ? AND stockActual >= ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, cantidadConsumida);
            ps.setBigDecimal(2, cantidadConsumida);
            ps.setInt(3, idLote);
            ps.setBigDecimal(4, cantidadConsumida);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean registrarIngresoLote(LoteInsumo lote) throws SQLException {
        String sql = "INSERT INTO dbo.LoteInsumo (idInsumo, idProveedor, nroLote, guiaRemision, "
                   + "fechaIngreso, fechaVencimiento, cantidadInicial, stockActual, temperaturaIngreso, estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lote.getIdInsumo());
            ps.setInt(2, lote.getIdProveedor());
            ps.setString(3, lote.getNroLote());
            ps.setString(4, lote.getGuiaRemision());
            ps.setTimestamp(5, Timestamp.valueOf(lote.getFechaIngreso()));
            ps.setDate(6, Date.valueOf(lote.getFechaVencimiento()));
            ps.setBigDecimal(7, lote.getCantidadInicial());
            ps.setBigDecimal(8, lote.getStockActual());
            ps.setBigDecimal(9, lote.getTemperaturaIngreso());
            ps.setString(10, lote.getEstado());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<LoteInsumo> listarLotesProximosVencer(int diasLimite) throws SQLException {
        List<LoteInsumo> lotes = new ArrayList<>();
        String sql = "SELECT idLote, idInsumo, nroLote, fechaVencimiento, stockActual "
                   + "FROM dbo.LoteInsumo "
                   + "WHERE stockActual > 0 AND DATEDIFF(day, GETDATE(), fechaVencimiento) <= ? "
                   + "ORDER BY fechaVencimiento ASC";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, diasLimite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LoteInsumo l = new LoteInsumo();
                    l.setIdLote(rs.getInt("idLote"));
                    l.setIdInsumo(rs.getInt("idInsumo"));
                    l.setNroLote(rs.getString("nroLote"));
                    l.setFechaVencimiento(rs.getDate("fechaVencimiento").toLocalDate());
                    l.setStockActual(rs.getBigDecimal("stockActual"));
                    lotes.add(l);
                }
            }
        }
        return lotes;
    }
}
