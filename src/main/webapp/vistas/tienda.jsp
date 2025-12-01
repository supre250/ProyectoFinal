<%--
  Created by IntelliJ IDEA.
  User: RAI2025
  Date: 17/11/2025
  Time: 9:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="models.Producto" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Tienda - Paula Producciones</title>

    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

    <style>
        .card:hover {
            transform: scale(1.03);
            transition: 0.2s;
        }
    </style>
</head>

<body>

<%@ include file="../components/navbar.jsp" %>

<div class="container mt-4">
    <h2 class="text-center mb-4">Productos Disponibles</h2>

    <div class="row">

        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("listaProductos");
            if (productos != null && !productos.isEmpty()) {
                for (Producto p : productos) {
        %>

        <div class="col-md-4 mb-4">
            <div class="card shadow">
                <img src="<%= p.getImagen() %>" class="card-img-top" height="200" alt="<%= p.getNombre() %>">

                <div class="card-body">
                    <h5><%= p.getNombre() %></h5>
                    <p><%= p.getDescripcion() %></p>
                    <h4>$<%= p.getPrecio() %></h4>

                    <form action="../../CarritoController" method="post">
                        <input type="hidden" name="id_producto" value="<%= p.getIdProducto() %>">
                        <button class="btn btn-primary w-100">Agregar al carrito</button>
                    </form>
                </div>
            </div>
        </div>

        <%
            }
        } else {
        %>

        <p class="text-center text-danger">No hay productos disponibles.</p>

        <% } %>

    </div>

</div>

</body>
</html>
