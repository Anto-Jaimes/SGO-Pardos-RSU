package pe.edu.utp.pardos.dao;

import pe.edu.utp.pardos.model.entity.ActaDonacion;
import java.sql.SQLException;
import java.util.List;

/**
 * Interface DAO para el modulo de Responsabilidad Social Universitaria y Donacion de Alimentos.
 */
public interface IActaDonacionDAO {
    int registrarActaDigital(ActaDonacion acta) throws SQLException;
    ActaDonacion buscarPorCodigo(String codigoActa) throws SQLException;
    boolean firmarRecepcionAlbergue(int idActa, String hashFirma) throws SQLException;
    List<ActaDonacion> listarActasHistoricas() throws SQLException;
}
