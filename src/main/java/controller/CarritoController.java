package controller;

import dao.CarritoDAO;
import dao.ProductoDAO;
import models.Carrito;
import models.Producto;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/CarritoController")
public class CarritoController extends HttpServlet {

    private CarritoDAO carritoDAO = new CarritoDAO();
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Agregar al carrito
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        Usuario u = (Usuario) session.getAttribute("usuario");
        int idProducto = Integer.parseInt(request.getParameter("id_producto"));
        int cantidad = 1;
        try {
            String cParam = request.getParameter("cantidad");
            if (cParam != null) cantidad = Integer.parseInt(cParam);
        } catch (NumberFormatException ignored) {}

        Producto p = productoDAO.findById(idProducto);
        if (p != null && p.getStock() >= cantidad) {
            Carrito c = new Carrito();
            c.setIdUsuario(u.getIdUsuario());
            c.setIdProducto(idProducto);
            c.setCantidad(cantidad);
            carritoDAO.agregar(c);
        }

        response.sendRedirect("CarritoController?action=ver");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        Usuario u = (Usuario) session.getAttribute("usuario");

        if ("ver".equals(action)) {
            List<models.Carrito> items = carritoDAO.listarPorUsuario(u.getIdUsuario());
            request.setAttribute("itemsCarrito", items);
            request.getRequestDispatcher("vistas/cliente/carrito.jsp").forward(request, response);
            return;
        } else if ("vaciar".equals(action)) {
            carritoDAO.vaciarPorUsuario(u.getIdUsuario());
            response.sendRedirect("vistas/cliente/carrito.jsp");
            return;
        } else if ("eliminar".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            carritoDAO.eliminar(id);
            response.sendRedirect("CarritoController?action=ver");
            return;
        }

        response.sendRedirect("vistas/cliente/tienda.jsp");
    }
}
