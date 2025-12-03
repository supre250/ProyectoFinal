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
    private ProductoDAO productoDAO = new ProductoDAO();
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
            // ✅ CORRECCIÓN AQUÍ: Usamos buscarPorId en lugar de guardar
            Producto p = productoDAO.buscarPorId(c.getIdProducto());

            if (p == null) continue; // Si el producto ya no existe, lo saltamos

            double sub = p.getPrecio() * c.getCantidad();

            DetalleFactura d = new DetalleFactura();
            d.setIdProducto(p.getIdProducto());
            d.setCantidad(c.getCantidad());
            d.setPrecioUnitario(p.getPrecio());
            d.setSubtotal(sub);

            detalles.add(d);
            subtotal += sub;
        }

        // Redondeo a 2 decimales para evitar problemas de coma flotante
        double iva = Math.round(subtotal * 0.12 * 100.0) / 100.0;
        double total = Math.round((subtotal + iva) * 100.0) / 100.0;

        Factura f = new Factura();
        f.setIdUsuario(u.getIdUsuario());
        f.setSubtotal(subtotal);
        f.setIva(iva);
        f.setTotal(total);

        int idFactura = facturaDAO.crearFactura(f, detalles);

        // Dentro del método doPost de FacturaController.java

        if (idFactura > 0) {
            carritoDAO.vaciarPorUsuario(u.getIdUsuario());

            // Formatear fecha
            String fechaStr = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            // Pasar datos al JSP
            request.setAttribute("idFactura", idFactura);
            request.setAttribute("total", total);
            request.setAttribute("subtotal", subtotal);
            request.setAttribute("iva", iva);
            request.setAttribute("fechaFactura", fechaStr);
            request.setAttribute("usuario", u);

            // También puedes pasar los detalles si quieres mostrar productos (opcional)
            request.getRequestDispatcher("vistas/cliente/factura_exito.jsp").forward(request, response);
        }
    }
}