
package controlador;
import java.sql.*;
public class Conexion {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "tienda_mass";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE + "?useSSL=false&serverTimezone=UTC";

    // Método que devuelve la conexión o lanza SQLException
    public static Connection getConnection() throws SQLException {
        try {
            // Opcional: registrar driver (actualmente los drivers modernos lo hacen automáticamente)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Si no está el driver en el classpath, informamos (pero intentamos conectar igualmente)
            System.err.println("Driver JDBC no encontrado en el classpath: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
