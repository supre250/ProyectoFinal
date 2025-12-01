package controller;

import dao.CarritoDAO;
import dao.FacturaDAO;
import dao.ProductoDAO;
import models.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/Facturar")
public class FacturaController extends HttpServlet {

    private CarritoDAO carritoDAO = new CarritoDAO();
    private ProductoDAO productoDAO = new ProductoDAO() {
        @Override
        public List<Producto> listarTodos() {
            return List.of();
        }

        @Override
        public Producto buscarPorId(int id) {
            return null;
        }

        @Override
        public boolean guardar(Producto p) {
            return false;
        }
    };
    private FacturaDAO facturaDAO = new FacturaDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        Usuario u = (Usuario) session.getAttribute("usuario");

        List<Carrito> items = carritoDAO.listarPorUsuario(u.getIdUsuario());
        if (items.isEmpty()) {
            request.setAttribute("msg", "No hay items en el carrito.");
            request.getRequestDispatcher("vistas/cliente/carrito.jsp").forward(request, response);
            return;
        }

        double subtotal = 0.0;
        List<DetalleFactura> detalles = new ArrayList<>();
        for (Carrito c : items) {
            Producto p = productobyIdSafe(c.getIdProducto());
            if (p == null) continue;
            double sub = p.getPrecio() * c.getCantidad();
            DetalleFactura d = new DetalleFactura();
            d.setIdProducto(p.getIdProducto());
            d.setCantidad(c.getCantidad());
            d.setPrecioUnitario(p.getPrecio());
            d.setSubtotal(sub);
            detalles.add(d);
            subtotal += sub;
        }

        double iva = Math.round(subtotal * 0.12 * 100.0) / 100.0; // ejemplo 12% IVA
        double total = subtotal + iva;

        Factura f = new Factura();
        f.setIdUsuario(u.getIdUsuario());
        f.setSubtotal(subtotal);
        f.setIva(iva);
        f.setTotal(total);

        int idFactura = facturaDAO.crearFactura(f, detalles);
        if (idFactura > 0) {
            // vaciar carrito del usuario
            carritoDAO.vaciarPorUsuario(u.getIdUsuario());
            request.setAttribute("idFactura", idFactura);
            request.getRequestDispatcher("vistas/cliente/factura_exito.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Error al generar la factura.");
            request.getRequestDispatcher("vistas/cliente/carrito.jsp").forward(request, response);
        }
    }

    private Producto productobyIdSafe(int id) {
        return productoDAO.findById(id);
    }
}
