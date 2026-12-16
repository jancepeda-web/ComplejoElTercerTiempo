package cl.duoc.complejoeltercertiempo.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {
    private static final String URL = "jdbc:sqlite:complejo_deportivo.db";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void inicializarBaseDatos() {
        String sql = """
            CREATE TABLE IF NOT EXISTS reservas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                rut_cliente TEXT NOT NULL,
                nombre_cliente TEXT NOT NULL,
                tipo_cancha TEXT NOT NULL,
                numero_cancha INTEGER NOT NULL,
                horas INTEGER NOT NULL,
                extra_especifico TEXT NOT NULL,
                costo_total REAL NOT NULL
            );
            """;
        try (Connection conn = obtenerConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error al inicializar BD: " + e.getMessage());
        }
    }
}