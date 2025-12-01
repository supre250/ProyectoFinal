package dao;

import models.Usuario;

import java.util.List;

public abstract class UsuarioDAO {

    public abstract Usuario login(String correo, String password);

    public abstract boolean insertar(Usuario u);

    public abstract boolean registrar(Usuario usuario);

    public abstract Usuario buscarPorId(int id);

    public abstract Usuario findByEmail(String correo);

    public abstract List<Usuario> listar();
}
