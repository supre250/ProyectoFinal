package controller;

import dao.UsuarioDAO;
import dao.UsuarioDAOImpl;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/RegistroController")
public class RegistroController extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        int idRol = Integer.parseInt(request.getParameter("id_rol")); // ← CORREGIDO: id_rol

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setCorreo(correo);
        u.setPassword(password);
        u.setTelefono(telefono);
        u.setDireccion(direccion);
        u.setIdRol(idRol);

        boolean ok = usuarioDAO.insertar(u);

        if (ok) {
            HttpSession session = request.getSession();
            session.setAttribute("usuario", u);
            response.sendRedirect("TiendaServlet"); // Redirige al servlet que carga productos
        } else {
            request.setAttribute("error", "Error al registrar usuario.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }
}