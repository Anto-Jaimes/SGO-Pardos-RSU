package pe.edu.utp.pardos.dao;

import pe.edu.utp.pardos.model.entity.Comanda;
import java.sql.SQLException;
import java.util.List;

/**
 * Interface DAO que define las operaciones de persistencia para la entidad Comanda.
 * Sigue el patron Data Access Object (DAO) para desacoplar el acceso SQL.
 */
public interface IComandaDAO {
    int registrarComandaTransaccional(Comanda comanda) throws SQLException;
    Comanda buscarPorId(int idComanda) throws SQLException;
    List<Comanda> listarComandasActivasPorSede(int idSede) throws SQLException;
    boolean actualizarEstado(int idComanda, String nuevoEstado) throws SQLException;
    boolean actualizarMontoTotal(int idComanda) throws SQLException;
}
