package controller;

import dao.ProductoDAO;
import models.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/productos")
public class ProductoController extends HttpServlet {

    private ProductoDAO productoDAO = new ProductoDAO() {
        @Override
        public List<Producto> listarTodos() {
            return List.of();
        }

        @Override
        public Producto buscarPorId(int id) {
            return null;
        }

        @Override
        public boolean guardar(Producto p) {
            return false;
        }
    };

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Producto> lista = productoDAO.listar();
        request.setAttribute("listaProductos", lista);

        // Si es llamada desde JSP cliente/tienda.jsp
        request.getRequestDispatcher("vistas/cliente/tienda.jsp").forward(request, response);
    }
}
