package controller;

import dao.UsuarioDAO;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO() {
        @Override
        public Usuario login(String correo, String password) {
            return null;
        }

        @Override
        public boolean insertar(Usuario u) {
            return false;
        }

        @Override
        public boolean registrar(Usuario usuario) {
            return false;
        }

        @Override
        public Usuario buscarPorId(int id) {
            return null;
        }

        @Override
        public Usuario findByEmail(String correo) {
            return null;
        }

        @Override
        public List<Usuario> listar() {
            return List.of();
        }
    };

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        Usuario u = usuarioDAO.findByEmail(correo);
        if (u != null) {
            // Nota: en producción compara hashes (bcrypt). Aquí comparación simple:
            if (u.getPassword().equals(password)) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", u);
                // redirigir según rol
                if (u.getIdRol() == 1) {
                    response.sendRedirect("vistas/admin/dashboard.jsp");
                } else if (u.getIdRol() == 3) {
                    response.sendRedirect("vistas/tecnico/soporte_dashboard.jsp");
                } else {
                    response.sendRedirect("vistas/cliente/tienda.jsp");
                }
                return;
            }
        }

        request.setAttribute("error", "Correo o contraseña incorrectos");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}