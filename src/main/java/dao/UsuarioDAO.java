package dao;

import models.Usuario;
import java.util.List;

public interface UsuarioDAO {
    Usuario login(String nombreUsuario, String password); // ahora por nombre
    boolean insertar(Usuario u);
    Usuario findByNombre(String nombre); // nuevo, para login
    Usuario findByEmail(String email);
    Usuario buscarPorId(int id);
    List<Usuario> listar();
}