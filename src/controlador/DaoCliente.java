
package controlador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
public class DaoCliente {
    // Insertar un cliente
    public boolean insertar(Cliente c) {
        String sql = "INSERT INTO clientes(dni, nombre, apellido, correo, clave, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getDni());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellido());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getClave());
            ps.setString(6, c.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar: " + ex.getMessage());
            return false;
        }
    }

    // Obtener por DNI
    public Cliente obtenerPorDni(String dni) {
        String sql = "SELECT dni, nombre, apellido, correo, clave, estado FROM clientes WHERE dni = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente();
                    c.setDni(rs.getString("dni"));
                    c.setNombre(rs.getString("nombre"));
                    c.setApellido(rs.getString("apellido"));
                    c.setCorreo(rs.getString("correo"));
                    c.setClave(rs.getString("clave"));
                    c.setEstado(rs.getString("estado"));
                    return c;
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error obtenerPorDni: " + ex.getMessage());
        }
        return null;
    }

    // Actualizar (por dni)
    public boolean actualizar(Cliente c) {
        String sql = "UPDATE clientes SET nombre = ?, apellido = ?, correo = ?, clave = ?, estado = ? WHERE dni = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getCorreo());
            ps.setString(4, c.getClave());
            ps.setString(5, c.getEstado());
            ps.setString(6, c.getDni());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizar: " + ex.getMessage());
            return false;
        }
    }

    // Eliminar por DNI
    public boolean eliminar(String dni) {
        String sql = "DELETE FROM clientes WHERE dni = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar: " + ex.getMessage());
            return false;
        }
    }

    // Listar todos
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT dni, nombre, apellido, correo, clave, estado FROM clientes";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setDni(rs.getString("dni"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setCorreo(rs.getString("correo"));
                c.setClave(rs.getString("clave"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        } catch (SQLException ex) {
            System.err.println("Error listarTodos: " + ex.getMessage());
        }
        return lista;
    }
}
