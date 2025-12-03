package controller;

import dao.ProductoDAO;
import models.Producto;
import models.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/ProductoController")
public class ProductoController extends HttpServlet {

    ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        if (u == null) { res.sendRedirect("login.jsp"); return; }

        String action = req.getParameter("action");
        if (action == null) action = "listar";

        // VERIFICAR PERMISOS DE GESTIÓN (Rol 1 y 3)
        boolean puedeGestionar = (u.getIdRol() == 1 || u.getIdRol() == 3);

        switch (action) {
            case "listar":
                req.setAttribute("productos", productoDAO.listarTodos());
                req.getRequestDispatcher("home.jsp").forward(req, res);
                break;

            case "nuevo":
                if (!puedeGestionar) { res.sendRedirect("ProductoController?action=listar"); return; }
                req.getRequestDispatcher("vistas/admin/form_producto.jsp").forward(req, res);
                break;

            case "editar":
                if (!puedeGestionar) { res.sendRedirect("ProductoController?action=listar"); return; }
                int idEditar = Integer.parseInt(req.getParameter("id"));
                Producto p = productoDAO.buscarPorId(idEditar);
                req.setAttribute("producto", p);
                req.getRequestDispatcher("vistas/admin/form_producto.jsp").forward(req, res);
                break;

            case "eliminar":
                if (!puedeGestionar) { res.sendRedirect("ProductoController?action=listar"); return; }
                int idEliminar = Integer.parseInt(req.getParameter("id"));
                productoDAO.eliminar(idEliminar);
                res.sendRedirect("ProductoController?action=listar");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // Guardar o Actualizar Productos
        String nombre = req.getParameter("nombre");
        String desc = req.getParameter("descripcion");
        double precio = Double.parseDouble(req.getParameter("precio"));
        int stock = Integer.parseInt(req.getParameter("stock"));
        String imagen = req.getParameter("imagen"); // Asumiendo que envías el nombre del archivo
        String idStr = req.getParameter("id");

        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(desc);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setImagen(imagen);
        p.setIdCategoria(1); // Default o añadir select en formulario

        if (idStr == null || idStr.isEmpty()) {
            productoDAO.guardar(p);
        } else {
            p.setIdProducto(Integer.parseInt(idStr));
            productoDAO.actualizar(p);
        }
        res.sendRedirect("ProductoController?action=listar");
    }
}