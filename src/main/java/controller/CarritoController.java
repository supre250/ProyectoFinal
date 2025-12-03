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

    CarritoDAO carritoDAO = new CarritoDAO();
    ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        if(u==null){ res.sendRedirect("login.jsp"); return; }

        String action = req.getParameter("action");

        if("agregar".equals(action)){
            int idP=Integer.parseInt(req.getParameter("id"));
            Carrito c = new Carrito();
            c.setIdUsuario(u.getIdUsuario());
            c.setIdProducto(idP);
            c.setCantidad(1);

            carritoDAO.agregar(c);
            res.sendRedirect("ProductoController?action=listar");
            return;
        }

        if("ver".equals(action)){
            req.setAttribute("items",carritoDAO.listarPorUsuario(u.getIdUsuario()));
            req.getRequestDispatcher("vistas/carrito.jsp").forward(req,res);
        }
    }
}
