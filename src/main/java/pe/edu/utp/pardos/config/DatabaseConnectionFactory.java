package pe.edu.utp.pardos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Fabrica de Conexiones JDBC con el servidor Microsoft SQL Server 2019.
 * Implementa el patron Singleton y gestion de transacciones para el sistema SGO-Pardos RSU.
 *
 * Curso: Analisis y Diseno de Sistemas de Informacion - UTP
 * Grupo 03: Jaimes Daza, Loa Rojas, Chavez Bernuy
 */
public class DatabaseConnectionFactory {

    private static final Logger LOGGER = Logger.getLogger(DatabaseConnectionFactory.class.getName());

    // Parametros de conexion a SQL Server 2019 (Instancia local / franquicia Pardos Chicken)
    private static final String SERVER = "localhost";
    private static final int PORT = 1433;
    private static final String DATABASE = "PardosChicken_RSU";
    private static final String USER = "sa_pardos";
    private static final String PASSWORD = "PardosSecurePassword2026!";

    private static final String JDBC_URL = String.format(
        "jdbc:sqlserver://%s:%d;databaseName=%s;encrypt=true;trustServerCertificate=true;loginTimeout=10;",
        SERVER, PORT, DATABASE
    );

    // Instancia unica (Singleton)
    private static DatabaseConnectionFactory instance;

    private DatabaseConnectionFactory() {
        try {
            // Carga dinamica del controlador JDBC de Microsoft SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            LOGGER.info("Controlador JDBC SQL Server 2019 cargado satisfactoriamente.");
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Error: No se encontro el controlador com.microsoft.sqlserver.jdbc.SQLServerDriver", e);
            throw new RuntimeException("Driver SQL Server no disponible en el classpath.", e);
        }
    }

    public static synchronized DatabaseConnectionFactory getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionFactory();
        }
        return instance;
    }

    /**
     * Obtiene una nueva conexion activa con SQL Server.
     * @return Objeto Connection con autocommit activado por defecto.
     * @throws SQLException Si ocurre un error de red o autenticacion con la base de datos.
     */
    public Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
            conn.setAutoCommit(true);
            return conn;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Fallo al conectar con la base de datos PardosChicken_RSU en el puerto 1433", e);
            throw e;
        }
    }

    /**
     * Cierra de manera segura una conexion verificando su estado previo.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                if (!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Error al cerrar la conexion SQL", e);
            }
        }
    }
}
