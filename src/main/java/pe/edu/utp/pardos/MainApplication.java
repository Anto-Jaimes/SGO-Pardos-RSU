package pe.edu.utp.pardos;

import pe.edu.utp.pardos.view.FrmComandaMozoView;

/**
 * Clase principal de arranque del prototipo ejecutable SGO-Pardos RSU.
 * Demuestra la integracion de la Arquitectura en Capas, patron MVC, patron DAO y conexion a BD.
 */
public class MainApplication {

    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gestion Operativa y RSU - Pardos Chicken");
        System.out.println("UTP - Analisis y Diseno de Sistemas de Informacion");
        System.out.println("Integrantes: Jaimes Daza Julibeth, Loa Rojas Jahn, Chavez Bernuy Josef");
        System.out.println("------------------------------------------------------------------");

        FrmComandaMozoView vista = new FrmComandaMozoView();
        vista.simularPedidoMozo();
    }
}
