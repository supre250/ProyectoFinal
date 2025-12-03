package dao;

import config.ConexionBD;
import models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // 1. LOGIN (Coincide con tus columnas)
    public Usuario login(String correo, String password) {
        String sql = "SELECT * FROM usuarios WHERE correo=? AND password=?";
        Usuario u = null;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario();
                    u.setIdUsuario(rs.getInt("id_usuario")); // PK según imagen
                    u.setNombre(rs.getString("nombre"));
                    u.setCorreo(rs.getString("correo"));
                    u.setPassword(rs.getString("password"));
                    u.setTelefono(rs.getString("telefono"));
                    u.setDireccion(rs.getString("direccion"));
                    u.setIdRol(rs.getInt("id_rol")); // FK según imagen
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return u;
    }

    // 2. INSERTAR (Ya lo tenías bien, solo confirmé columnas)
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, correo, password, telefono, direccion, id_rol) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getDireccion());
            ps.setInt(6, u.getIdRol());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. LISTAR (Faltaba este método para el case "listar" del Controller)
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario")); // Ojo: id_usuario en la BDD
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setPassword(rs.getString("password"));
                u.setTelefono(rs.getString("telefono"));
                u.setDireccion(rs.getString("direccion"));
                u.setIdRol(rs.getInt("id_rol"));

                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 4. ELIMINAR (Faltaba este método para el case "eliminar" del Controller)
    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?"; // Usamos la PK correcta

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}