package duoc.cl.examen_restaurante.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mariadb://localhost:3306/pedido";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionBD() {
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
