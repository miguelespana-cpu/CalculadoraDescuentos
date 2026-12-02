
package service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConsultarHistorial {

    public static void main(String[] args) {

        String sql = "SELECT * FROM historial_descuentos";

        try (Connection conexion = ConexionBD.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            System.out.println("HISTORIAL DE DESCUENTOS");
            System.out.println("----------------------");

            while (resultado.next()) {
                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Monto: " + resultado.getDouble("monto"));
                System.out.println("Descuento: " + resultado.getDouble("descuento"));
                System.out.println("Total final: " + resultado.getDouble("total_final"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
