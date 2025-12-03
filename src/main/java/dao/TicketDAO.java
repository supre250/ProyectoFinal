package dao;

import config.ConexionBD;
import models.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public boolean crear(Ticket t) {
        String sql = "INSERT INTO soporte_tecnico(id_usuario, titulo, descripcion, estado, fecha_creacion) VALUES (?,?,?,?,NOW())";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, t.getIdUsuario());
            ps.setString(2, t.getTitulo());
            ps.setString(3, t.getDescripcion());
            ps.setString(4, t.getEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Ticket> listarPorUsuario(int idUsuario) {
        String sql = "SELECT * FROM soporte_tecnico WHERE id_usuario = ?";
        List<Ticket> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(extraer(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    private Ticket extraer(ResultSet rs) throws SQLException {
        Ticket t = new Ticket();
        t.setIdTicket(rs.getInt("id_ticket"));
        t.setIdUsuario(rs.getInt("id_usuario"));
        t.setTitulo(rs.getString("titulo"));
        t.setDescripcion(rs.getString("descripcion"));
        t.setEstado(rs.getString("estado"));
        t.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        return t;
    }
}
