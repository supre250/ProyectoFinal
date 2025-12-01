package dao;

import config.ConexionBD;
import models.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl extends UsuarioDAO {

    @Override
    public Usuario login(String correo, String password) {
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return obtenerUsuarioDesdeResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios(nombre, correo, password, telefono, direccion, id_rol) VALUES (?,?,?,?,?,?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getDireccion());
            ps.setInt(6, u.getIdRol());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    u.setIdUsuario(rs.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return false;
    }

    @Override
    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return obtenerUsuarioDesdeResultSet(rs);
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return null;
    }

    @Override
    public Usuario findByEmail(String correo) {
        String sql = "SELECT * FROM usuarios WHERE correo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return obtenerUsuarioDesdeResultSet(rs);
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return null;
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(obtenerUsuarioDesdeResultSet(rs));
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return lista;
    }

    private Usuario obtenerUsuarioDesdeResultSet(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("correo"),
                rs.getString("password"),
                rs.getString("telefono"),
                rs.getString("direccion"),
                rs.getInt("id_rol")
        );
    }
}
