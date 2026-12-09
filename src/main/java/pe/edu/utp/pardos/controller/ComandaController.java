package pe.edu.utp.pardos.controller;

import pe.edu.utp.pardos.model.entity.Comanda;
import pe.edu.utp.pardos.service.impl.ComandaServiceImpl;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Controlador MVC para orquestar las peticiones entre la interfaz de usuario (View)
 * y la logica de negocio (Service).
 */
public class ComandaController {

    private final ComandaServiceImpl comandaService;

    public ComandaController() {
        this.comandaService = new ComandaServiceImpl();
    }

    /**
     * Procesa la solicitud enviada desde la tablet del mozo.
     */
    public Map<String, Object> atenderRegistroComanda(Comanda comanda) {
        Map<String, Object> respuesta = new HashMap<>();
        try {
            int idComanda = comandaService.crearComanda(comanda);
            respuesta.put("codigo", 200);
            respuesta.put("mensaje", "Comanda #" + idComanda + " registrada exitosamente.");
            respuesta.put("idComanda", idComanda);
            respuesta.put("total", comanda.getTotal());
        } catch (IllegalArgumentException e) {
            respuesta.put("codigo", 400);
            respuesta.put("mensaje", "Validacion fallida: " + e.getMessage());
        } catch (SQLException e) {
            respuesta.put("codigo", 500);
            respuesta.put("mensaje", "Error en servidor de base de datos SQL Server: " + e.getMessage());
        }
        return respuesta;
    }

    public Map<String, Object> marcarComandaLista(int idComanda) {
        Map<String, Object> respuesta = new HashMap<>();
        try {
            boolean exito = comandaService.marcarPedidoListo(idComanda);
            if (exito) {
                respuesta.put("codigo", 200);
                respuesta.put("mensaje", "Pedido listo para entrega en mesa.");
            } else {
                respuesta.put("codigo", 404);
                respuesta.put("mensaje", "Comanda no encontrada.");
            }
        } catch (SQLException e) {
            respuesta.put("codigo", 500);
            respuesta.put("mensaje", "Error de persistencia: " + e.getMessage());
        }
        return respuesta;
    }
}
