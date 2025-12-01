package controller;

import dao.ProductoDAO;
import dao.ProductoDAOImpl;
import models.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/TiendaServlet")
public class TiendaServlet extends HttpServlet {

    private ProductoDAO productoDAO = new ProductoDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Producto> productos = productoDAO.listarTodos();
        request.setAttribute("listaProductos", productos);

        request.getRequestDispatcher("/vistas/cliente/tienda.jsp").forward(request, response);
    }
}