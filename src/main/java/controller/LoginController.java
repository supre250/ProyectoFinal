package controller;

import dao.UsuarioDAO;
import dao.UsuarioDAOImpl;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombreUsuario = request.getParameter("nombre_usuario"); // ← CAMBIADO
        String password = request.getParameter("password");

        // Buscar usuario por nombre (no por correo)
        Usuario u = usuarioDAO.findAny(nombreUsuario); // ← Necesitas implementar este método

        if (u != null) {
            // En producción: compara hashes con bcrypt
            if (u.getPassword().equals(password)) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", u);

                // Redirigir según rol
                if (u.getIdRol() == 1) {
                    response.sendRedirect("vistas/admin/dashboard.jsp");
                } else if (u.getIdRol() == 3) {
                    response.sendRedirect("vistas/tecnico/soporte_dashboard.jsp");
                } else {
                    response.sendRedirect("TiendaServlet"); // ← Redirige a la tienda con productos
                }
                return;
            }
        }

        request.setAttribute("error", "Nombre de usuario o contraseña incorrectos");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}