package vallegrande.edu.pe.gestion_de_estudiantes.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String HOST     = "localhost";
    private static final String PORT     = "3306";
    private static final String DATABASE = "sistema_estudiantes";
    private static final String USER     = "root";
    private static final String PASSWORD = "josemaria";

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
                    + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static Connection instancia = null;

    public static Connection getConexion() throws SQLException {
        if (instancia == null || instancia.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                instancia = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver no encontrado: " + e.getMessage());
            }
        }
        return instancia;
    }
}