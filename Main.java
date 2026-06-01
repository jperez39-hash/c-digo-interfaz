import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Objects;

public class ConexionBD {
    private String motor;
    private String host;
    private String puerto;
    private String usuario;
    private String password;
    private String baseDatos;
    private Connection conexion;

    public ConexionBD(String motor, String host, String puerto, String baseDatos, String usuario, String password) {
        this.motor = motor.toLowerCase();
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
        this.usuario = usuario;
        this.password = password;
    }

    public Connection conectar() {
        try {
            String url = "";
            if (motor.equals("oracle")) {
                // Driver específico para Oracle
                Class.forName("oracle.jdbc.driver.OracleDriver");
                if (Objects.isNull(host) || Objects.isNull(puerto) || Objects.isNull(baseDatos)) {
                    throw new IllegalArgumentException("Host, puerto o base de datos no pueden ser nulos");
                }
                url = "jdbc:oracle:thin:@" + host + ":" + puerto + ":" + baseDatos;
            }
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexión exitosa a " + motor);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC para Oracle.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.err.println("Error en los parámetros de conexión: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
        return conexion;
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión cerrada");
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión");
        }
    }
}