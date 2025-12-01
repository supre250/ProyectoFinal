package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.*;

@WebServlet("/tienda")
public class TiendaController extends HttpServlet {

    ProductoDAOImpl productoDAO = new ProductoDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {

        req.setAttribute("productos", productoDAO.listar());
        req.getRequestDispatcher("vistas/tienda.jsp").forward(req, resp);
    }
}
