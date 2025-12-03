package controller;

import dao.UsuarioDAO;
import models.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/UsuarioController")
public class UsuarioController extends HttpServlet {

    UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");

        // SEGURIDAD: Solo Admin (1) y Soporte (3) pueden entrar aquí
        if (u == null || (u.getIdRol() != 1 && u.getIdRol() != 3)) {
            res.sendRedirect("ProductoController?action=listar");
            return;
        }

        String action = req.getParameter("action");
        if(action == null) action = "listar";

        switch (action) {
            case "listar":
                req.setAttribute("listaUsuarios", usuarioDAO.listar()); // Asegúrate de crear listar() en UsuarioDAO
                req.getRequestDispatcher("vistas/admin/clientes.jsp").forward(req, res);
                break;
            case "eliminar":
                int id = Integer.parseInt(req.getParameter("id"));
                usuarioDAO.eliminar(id); // Asegúrate de crear eliminar() en UsuarioDAO
                res.sendRedirect("UsuarioController?action=listar");
                break;
        }
    }
}