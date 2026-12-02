
package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class BaseDatosService {

    public String probarConexion() {

        try (Connection conexion = ConexionBD.conectar();
             Statement sentencia = conexion.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS historial_descuentos ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "monto REAL NOT NULL, "
                    + "descuento REAL NOT NULL, "
                    + "total_final REAL NOT NULL"
                    + ")";

            sentencia.execute(sql);

            return "Conexion SQLite exitosa."
                    + "\nTabla historial_descuentos preparada.";

        } catch (SQLException e) {

            return "Error de conexion con SQLite: "
                    + e.getMessage();
        }
    }


public void guardarDescuento(double monto, double descuento, double totalFinal)
        throws SQLException {

    String sql = "INSERT INTO historial_descuentos "
            + "(monto, descuento, total_final) VALUES (?, ?, ?)";

    try (Connection conexion = ConexionBD.conectar();
         java.sql.PreparedStatement sentencia =
                 conexion.prepareStatement(sql)) {

        sentencia.setDouble(1, monto);
        sentencia.setDouble(2, descuento);
        sentencia.setDouble(3, totalFinal);

        sentencia.executeUpdate();
    }
}

}
