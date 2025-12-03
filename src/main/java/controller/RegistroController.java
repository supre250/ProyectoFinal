package controller;

import dao.UsuarioDAO;
import models.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/RegistroController")
public class RegistroController extends HttpServlet {

    // Instanciamos el DAO
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        // Importante: Configurar UTF-8 para recibir bien ñ y tildes
        req.setCharacterEncoding("UTF-8");

        // 1. Recoger datos del formulario
        Usuario u = new Usuario();
        u.setNombre(req.getParameter("nombre"));
        u.setCorreo(req.getParameter("correo"));
        u.setPassword(req.getParameter("password"));
        u.setTelefono(req.getParameter("telefono"));
        u.setDireccion(req.getParameter("direccion"));
        u.setIdRol(2); // Asignamos rol de CLIENTE (2) por defecto

        // 2. Intentamos insertar en la BD
        boolean ok = usuarioDAO.insertar(u);

        if(!ok){
            // Si falla (ej. correo duplicado), volvemos al formulario con error
            req.setAttribute("error", "No se pudo registrar. Verifique si el correo ya existe.");
            req.getRequestDispatcher("registro.jsp").forward(req, res);
            return;
        }

        // 3. LOGIN AUTOMÁTICO PARA OBTENER EL ID
        // Como el objeto 'u' de arriba no tiene ID (porque es autoincrementable),
        // consultamos a la base de datos para traer el usuario completo (con ID).
        Usuario usuarioRegistrado = usuarioDAO.login(u.getCorreo(), u.getPassword());

        if (usuarioRegistrado != null) {
            // Guardamos el usuario COMPLETO en la sesión
            HttpSession session = req.getSession();
            session.setAttribute("usuario", usuarioRegistrado);

            // Redirigir al Home (suponiendo que tienes un Controlador principal)
            res.sendRedirect("Controlador?accion=Home");
        } else {
            // Caso raro: se registró pero no se pudo leer. Mandar al login manual.
            res.sendRedirect("login.jsp");
        }
    }
}