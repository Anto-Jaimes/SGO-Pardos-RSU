package pe.edu.utp.pardos.view;

import pe.edu.utp.pardos.controller.ComandaController;
import pe.edu.utp.pardos.model.entity.Comanda;
import pe.edu.utp.pardos.model.entity.DetalleComanda;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Vista de simulacion para la Tablet del Mozo (Android PWA).
 * Representa la Capa de Presentacion del patron MVC.
 */
public class FrmComandaMozoView {

    private final ComandaController controller;

    public FrmComandaMozoView() {
        this.controller = new ComandaController();
    }

    public void simularPedidoMozo() {
        System.out.println("==================================================");
        System.out.println(" [PARDOS CHICKEN] COMANDERO MOVIL - SALON 1");
        System.out.println("==================================================");

        // Creacion de comanda en Mesa 4
        Comanda comanda = new Comanda(4, 101, "SALON");

        // Agregando productos tipicos de Pardos Chicken
        comanda.addDetalle(new DetalleComanda(1, "1/4 Pardos Brasa Parte Pecho", 2, new BigDecimal("27.90"), "Con papas fritas y ensalada fresca"));
        comanda.addDetalle(new DetalleComanda(5, "Chicha Pardos 1 Litro", 1, new BigDecimal("16.50"), "Bien helada"));
        comanda.addDetalle(new DetalleComanda(8, "Porcion Anticuchos (2 palitos)", 1, new BigDecimal("24.00"), "Termino medio"));

        System.out.println("Enviando comanda al controlador MVC...");
        Map<String, Object> resp = controller.atenderRegistroComanda(comanda);

        System.out.println("Respuesta del Sistema: " + resp.get("mensaje"));
        System.out.println("Total a Pagar: S/ " + resp.get("total"));
        System.out.println("==================================================");
    }
}
