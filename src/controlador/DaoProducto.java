
package controlador;
import modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class DaoProducto {
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO productos(sku, nombre, marca, categoria, color, tamano, peso, ubicacion_cod_almacen) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getSku());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setString(5, p.getColor());
            ps.setString(6, p.getTamano());
            ps.setString(7, p.getPeso());
            ps.setString(8, p.getUbicacionCodAlmacen());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar producto: " + ex.getMessage());
            return false;
        }
    }

    public Producto obtenerPorSku(int sku) {
        String sql = "SELECT sku, nombre, marca, categoria, color, tamano, peso, ubicacion_cod_almacen FROM productos WHERE sku = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setSku(rs.getInt("sku"));
                    p.setNombre(rs.getString("nombre"));
                    p.setMarca(rs.getString("marca"));
                    p.setCategoria(rs.getString("categoria"));
                    p.setColor(rs.getString("color"));
                    p.setTamano(rs.getString("tamano"));
                    p.setPeso(rs.getString("peso"));
                    p.setUbicacionCodAlmacen(rs.getString("ubicacion_cod_almacen"));
                    return p;
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error obtenerPorSku: " + ex.getMessage());
        }
        return null;
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET nombre = ?, marca = ?, categoria = ?, color = ?, tamano = ?, peso = ?, ubicacion_cod_almacen = ? " +
                     "WHERE sku = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setString(4, p.getColor());
            ps.setString(5, p.getTamano());
            ps.setString(6, p.getPeso());
            ps.setString(7, p.getUbicacionCodAlmacen());
            ps.setInt(8, p.getSku());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizar producto: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int sku) {
        String sql = "DELETE FROM productos WHERE sku = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sku);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar producto: " + ex.getMessage());
            return false;
        }
    }

    public List<Producto> listarTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT sku, nombre, marca, categoria, color, tamano, peso, ubicacion_cod_almacen FROM productos";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setSku(rs.getInt("sku"));
                p.setNombre(rs.getString("nombre"));
                p.setMarca(rs.getString("marca"));
                p.setCategoria(rs.getString("categoria"));
                p.setColor(rs.getString("color"));
                p.setTamano(rs.getString("tamano"));
                p.setPeso(rs.getString("peso"));
                p.setUbicacionCodAlmacen(rs.getString("ubicacion_cod_almacen"));
                lista.add(p);
            }
        } catch (SQLException ex) {
            System.err.println("Error listarProductos: " + ex.getMessage());
        }
        return lista;
    }
}
