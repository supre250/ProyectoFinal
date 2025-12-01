package controller;

import config.ConexionBD;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/testConexion")
public class TestConexionController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Connection con = ConexionBD.getConnection();

        if (con != null) {
            request.setAttribute("mensaje", "Conexion exitosa a la base de datos");
        } else {
            request.setAttribute("mensaje", "No se pudo conectar a la base de datos");
        }

        request.getRequestDispatcher("vistas/testConexion.jsp").forward(request, response);
    }
}
