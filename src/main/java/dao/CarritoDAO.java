package dao;

import config.ConexionBD;
import models.Carrito;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CarritoDAO {

    public boolean agregar(Carrito c) {
        String sql = "INSERT INTO carrito (id_usuario, id_producto, cantidad, fecha_agregado) VALUES (?, ?, ?, NOW())";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdUsuario());
            ps.setInt(2, c.getIdProducto());
            ps.setInt(3, c.getCantidad());
            int filas = ps.executeUpdate();
            return filas >= 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Carrito> listarPorUsuario(int idUsuario) {
        List<Carrito> lista = new ArrayList<>();
        String sql = "SELECT * FROM carrito WHERE id_usuario = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Carrito c = new Carrito();
                    c.setIdCarrito(rs.getInt("id_carrito"));
                    c.setIdUsuario(rs.getInt("id_usuario"));
                    c.setIdProducto(rs.getInt("id_producto"));
                    c.setCantidad(rs.getInt("cantidad"));
                    // fecha_agregado omitted parsing for brevity
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean eliminar(int idCarrito) {
        String sql = "DELETE FROM carrito WHERE id_carrito = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCarrito);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean vaciarPorUsuario(int idUsuario) {
        String sql = "DELETE FROM carrito WHERE id_usuario = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            return ps.executeUpdate() >= 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}