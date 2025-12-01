package dao;

import models.Producto;
import java.util.List;

public interface ProductoDAO {
    List<Producto> listarTodos();
    Producto buscarPorId(int id);
    boolean guardar(Producto p);      // insertar o actualizar según contexto
    boolean insertar(Producto p);
    boolean actualizar(Producto p);
    boolean eliminar(int id);
}