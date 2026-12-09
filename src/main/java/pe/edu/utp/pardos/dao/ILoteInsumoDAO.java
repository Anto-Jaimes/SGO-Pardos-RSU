package pe.edu.utp.pardos.dao;

import pe.edu.utp.pardos.model.entity.LoteInsumo;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Interface DAO para la gestion de lotes con logica estricta FEFO (First Expired, First Out).
 */
public interface ILoteInsumoDAO {
    List<LoteInsumo> buscarLotesFEFOPorInsumo(int idInsumo) throws SQLException;
    boolean descontarStockLote(int idLote, BigDecimal cantidadConsumida) throws SQLException;
    boolean registrarIngresoLote(LoteInsumo lote) throws SQLException;
    List<LoteInsumo> listarLotesProximosVencer(int diasLimite) throws SQLException;
}
