package dao;

import config.ConexionBD;
import models.Factura;
import models.DetalleFactura;

import java.sql.*;
import java.util.List;

public class FacturaDAO {

    public int crearFactura(Factura f, List<DetalleFactura> detalles) {
        String sqlFactura = "INSERT INTO facturas (id_usuario, fecha, subtotal, iva, total) VALUES (?, NOW(), ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_factura (id_factura, id_producto, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
        int generatedId = -1;

        Connection con = null;
        PreparedStatement psFact = null;
        PreparedStatement psDet = null;
        ResultSet rs = null;

        try {
            con = ConexionBD.getConnection();
            con.setAutoCommit(false);

            psFact = con.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS);
            psFact.setInt(1, f.getIdUsuario());
            psFact.setDouble(2, f.getSubtotal());
            psFact.setDouble(3, f.getIva());
            psFact.setDouble(4, f.getTotal());
            psFact.executeUpdate();

            rs = psFact.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            } else {
                con.rollback();
                return -1;
            }

            psDet = con.prepareStatement(sqlDetalle);
            for (DetalleFactura d : detalles) {
                psDet.setInt(1, generatedId);
                psDet.setInt(2, d.getIdProducto());
                psDet.setInt(3, d.getCantidad());
                psDet.setDouble(4, d.getPrecioUnitario());
                psDet.setDouble(5, d.getSubtotal());
                psDet.addBatch();
            }
            psDet.executeBatch();

            con.commit();
            return generatedId;

        } catch (SQLException e) {
            e.printStackTrace();
            try { if (con != null) con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return -1;
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (psFact != null) psFact.close(); } catch (SQLException ignored) {}
            try { if (psDet != null) psDet.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.setAutoCommit(true); con.close(); } catch (SQLException ignored) {}
        }
    }
}