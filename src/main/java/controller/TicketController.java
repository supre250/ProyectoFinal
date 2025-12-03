package controller;

import dao.TicketDAO;
import models.Usuario;
import models.Ticket;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

@WebServlet("/TicketController")
public class TicketController extends HttpServlet {

    TicketDAO ticketDAO = new TicketDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        if(u==null){ res.sendRedirect("login.jsp"); return; }

        if(u.getIdRol()!=3){ res.sendRedirect("index.jsp"); return; }

        req.setAttribute("tickets",ticketDAO.listarPorUsuario(u.getIdUsuario()));
        req.getRequestDispatcher("vistas/tecnico/tickets.jsp").forward(req,res);
    }
}

