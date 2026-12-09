package pe.edu.utp.pardos.dao.impl;

import pe.edu.utp.pardos.config.DatabaseConnectionFactory;
import pe.edu.utp.pardos.dao.IComandaDAO;
import pe.edu.utp.pardos.model.entity.Comanda;
import pe.edu.utp.pardos.model.entity.DetalleComanda;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementacion JDBC del patron DAO para Comanda con soporte de transacciones atomicas (ACID).
 */
public class ComandaDAOImpl implements IComandaDAO {

    private static final Logger LOGGER = Logger.getLogger(ComandaDAOImpl.class.getName());
    private final DatabaseConnectionFactory connectionFactory;

    public ComandaDAOImpl() {
        this.connectionFactory = DatabaseConnectionFactory.getInstance();
    }

    @Override
    public int registrarComandaTransaccional(Comanda comanda) throws SQLException {
        String sqlCabecera = "INSERT INTO dbo.Comanda (idMesa, idMozo, fechaHora, tipoAtencion, estado, total) "
                           + "VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO dbo.DetalleComanda (idComanda, idPlato, cantidad, precioUnitario, subtotal, observaciones, estadoItem) "
                          + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement psCabecera = null;
        PreparedStatement psDetalle = null;
        ResultSet rsGeneratedKeys = null;

        try {
            conn = connectionFactory.getConnection();
            // INICIO DE TRANSACCION ATOMICA (ACID)
            conn.setAutoCommit(false);

            psCabecera = conn.prepareStatement(sqlCabecera, Statement.RETURN_GENERATED_KEYS);
            psCabecera.setInt(1, comanda.getIdMesa());
            psCabecera.setInt(2, comanda.getIdMozo());
            psCabecera.setTimestamp(3, Timestamp.valueOf(comanda.getFechaHora()));
            psCabecera.setString(4, comanda.getTipoAtencion());
            psCabecera.setString(5, comanda.getEstado());
            psCabecera.setBigDecimal(6, comanda.getTotal());

            int rowsAffected = psCabecera.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Error al insertar la cabecera de la comanda, ninguna fila afectada.");
            }

            rsGeneratedKeys = psCabecera.getGeneratedKeys();
            int idComandaGenerado;
            if (rsGeneratedKeys.next()) {
                idComandaGenerado = rsGeneratedKeys.getInt(1);
                comanda.setIdComanda(idComandaGenerado);
            } else {
                throw new SQLException("No se pudo obtener el ID autogenerado de la comanda.");
            }

            // Insercion por lotes de los detalles de la comanda
            psDetalle = conn.prepareStatement(sqlDetalle);
            for (DetalleComanda item : comanda.getDetalles()) {
                psDetalle.setInt(1, idComandaGenerado);
                psDetalle.setInt(2, item.getIdPlato());
                psDetalle.setInt(3, item.getCantidad());
                psDetalle.setBigDecimal(4, item.getPrecioUnitario());
                psDetalle.setBigDecimal(5, item.getSubtotal());
                psDetalle.setString(6, item.getObservaciones());
                psDetalle.setString(7, item.getEstadoItem());
                psDetalle.addBatch();
            }
            psDetalle.executeBatch();

            // COMMIT DE LA TRANSACCION
            conn.commit();
            LOGGER.info("Comanda #" + idComandaGenerado + " registrada con exito en base de datos.");
            return idComandaGenerado;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    LOGGER.log(Level.WARNING, "Error detectado. Ejecutando ROLLBACK de la comanda.", e);
                    conn.rollback();
                } catch (SQLException exRollback) {
                    LOGGER.log(Level.SEVERE, "Fallo al ejecutar rollback de comanda", exRollback);
                }
            }
            throw e;
        } finally {
            if (rsGeneratedKeys != null) rsGeneratedKeys.close();
            if (psDetalle != null) psDetalle.close();
            if (psCabecera != null) psCabecera.close();
            DatabaseConnectionFactory.closeConnection(conn);
        }
    }

    @Override
    public Comanda buscarPorId(int idComanda) throws SQLException {
        String sql = "SELECT idComanda, idMesa, idMozo, fechaHora, tipoAtencion, estado, total "
                   + "FROM dbo.Comanda WHERE idComanda = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idComanda);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Comanda c = new Comanda();
                    c.setIdComanda(rs.getInt("idComanda"));
                    c.setIdMesa(rs.getInt("idMesa"));
                    c.setIdMozo(rs.getInt("idMozo"));
                    c.setFechaHora(rs.getTimestamp("fechaHora").toLocalDateTime());
                    c.setTipoAtencion(rs.getString("tipoAtencion"));
                    c.setEstado(rs.getString("estado"));
                    c.setTotal(rs.getBigDecimal("total"));
                    return c;
                }
            }
        }
        return null;
    }

    @Override
    public List<Comanda> listarComandasActivasPorSede(int idSede) throws SQLException {
        List<Comanda> lista = new ArrayList<>();
        String sql = "SELECT idComanda, idMesa, idMozo, fechaHora, tipoAtencion, estado, total "
                   + "FROM dbo.Comanda WHERE estado IN ('REGISTRADA', 'EN_COCINA', 'LISTA') ORDER BY fechaHora ASC";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Comanda c = new Comanda();
                c.setIdComanda(rs.getInt("idComanda"));
                c.setIdMesa(rs.getInt("idMesa"));
                c.setIdMozo(rs.getInt("idMozo"));
                c.setFechaHora(rs.getTimestamp("fechaHora").toLocalDateTime());
                c.setTipoAtencion(rs.getString("tipoAtencion"));
                c.setEstado(rs.getString("estado"));
                c.setTotal(rs.getBigDecimal("total"));
                lista.add(c);
            }
        }
        return lista;
    }

    @Override
    public boolean actualizarEstado(int idComanda, String nuevoEstado) throws SQLException {
        String sql = "UPDATE dbo.Comanda SET estado = ? WHERE idComanda = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idComanda);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizarMontoTotal(int idComanda) throws SQLException {
        String sql = "UPDATE dbo.Comanda SET total = (SELECT ISNULL(SUM(subtotal), 0) FROM dbo.DetalleComanda WHERE idComanda = ?) "
                   + "WHERE idComanda = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idComanda);
            ps.setInt(2, idComanda);
            return ps.executeUpdate() > 0;
        }
    }
}
