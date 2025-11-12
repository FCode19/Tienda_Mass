/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlador;
import java.sql.Connection;
public class TestConexion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Connection con = Conexion.getConnection()) {
            if (con != null && !con.isClosed()) {
                System.out.println("Conexión exitosa a la BD 'tienda_mass'.");
                System.out.println("Auto-commit: " + con.getAutoCommit());
            } else {
                System.out.println("No se pudo establecer la conexión (objeto Connection nulo o cerrado).");
            }
        } catch (Exception ex) {
            System.err.println("Fallo al conectar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
}
