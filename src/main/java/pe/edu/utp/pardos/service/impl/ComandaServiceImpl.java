package pe.edu.utp.pardos.service.impl;

import pe.edu.utp.pardos.dao.IComandaDAO;
import pe.edu.utp.pardos.dao.impl.ComandaDAOImpl;
import pe.edu.utp.pardos.model.entity.Comanda;
import pe.edu.utp.pardos.model.entity.DetalleComanda;

import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Capa de Logica de Negocio (Service Layer) que implementa las reglas de operacion en salon y KDS.
 */
public class ComandaServiceImpl {

    private final IComandaDAO comandaDAO;

    public ComandaServiceImpl() {
        this.comandaDAO = new ComandaDAOImpl();
    }

    public ComandaServiceImpl(IComandaDAO comandaDAO) {
        this.comandaDAO = comandaDAO;
    }

    /**
     * Valida y procesa el registro de una comanda antes de persistirla en base de datos.
     */
    public int crearComanda(Comanda comanda) throws IllegalArgumentException, SQLException {
        // Regla 1: Validar mesa activa
        if (comanda.getIdMesa() <= 0) {
            throw new IllegalArgumentException("Error: La mesa seleccionada no es valida.");
        }
        // Regla 2: Validar que contenga al menos un item
        if (comanda.getDetalles() == null || comanda.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("Error: La comanda debe contener al menos un producto.");
        }
        // Regla 3: Recalcular totales e impuestos
        comanda.calcularTotal();

        // Persistencia a traves del patron DAO
        return comandaDAO.registrarComandaTransaccional(comanda);
    }

    /**
     * Calcula el color del semaforo KDS segun la duracion transcurrida desde el registro.
     * @param fechaCreacion Momento de emision de la comanda.
     * @return VERDE (<10 min), AMARILLO (10-15 min), ROJO (>15 min).
     */
    public String calcularSemaforoKDS(LocalDateTime fechaCreacion) {
        long minutos = Duration.between(fechaCreacion, LocalDateTime.now()).toMinutes();
        if (minutos < 10) {
            return "VERDE";
        } else if (minutos <= 15) {
            return "AMARILLO";
        } else {
            return "ROJO_CRITICO";
        }
    }

    public boolean marcarPedidoListo(int idComanda) throws SQLException {
        return comandaDAO.actualizarEstado(idComanda, "LISTA");
    }

    public List<Comanda> obtenerComandasEnCocina(int idSede) throws SQLException {
        return comandaDAO.listarComandasActivasPorSede(idSede);
    }
}
