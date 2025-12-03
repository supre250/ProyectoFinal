package controller;

import dao.UsuarioDAO;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

    UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        String correo = req.getParameter("correo"); // Asegúrate que en el JSP el name sea "correo"
        String password = req.getParameter("password");

        Usuario u = usuarioDAO.login(correo, password);

        if(u == null){
            req.setAttribute("error", "Usuario o contraseña incorrectos");
            req.getRequestDispatcher("login.jsp").forward(req, res);
            return;
        }

        // Guardamos usuario en sesión
        req.getSession().setAttribute("usuario", u);

        // CORRECCIÓN IMPORTANTE:
        // Redirigimos al controlador de productos para cargar el catálogo inmediatamente.
        // No mandamos a un JSP directo, sino al Servlet.
        res.sendRedirect("ProductoController?action=listar");
    }
}