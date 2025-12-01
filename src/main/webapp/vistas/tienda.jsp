<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, models.Producto" %>

<!DOCTYPE html>
<html>
<head>
    <title>Tienda Online</title>
    <style>
        .product-card {
            border: 1px solid #ddd;
            padding: 15px;
            margin: 10px;
            width: 250px;
            display: inline-block;
            text-align: center;
        }
        .product-image {
            max-width: 100%;
            height: auto;
        }
        .price {
            font-weight: bold;
            color: #e74c3c;
        }
    </style>
</head>
<body>

<jsp:include page="../components/navbar.jsp" />

<h2>Nuestros Productos</h2>

<div style="margin: 20px;">
    <%
        List<Producto> productos = (List<Producto>) request.getAttribute("listaProductos");
        if (productos != null && !productos.isEmpty()) {
            for (Producto p : productos) {
    %>
    <div class="product-card">
        <% if (p.getImagen() != null && !p.getImagen().isEmpty()) { %>
        <img src="images/<%= p.getImagen() %>" alt="<%= p.getNombre() %>" class="product-image">
        <% } else { %>
        <div style="height: 150px; background: #f0f0f0; display: flex; align-items: center; justify-content: center;">
            Sin imagen
        </div>
        <% } %>
        <h3><%= p.getNombre() %></h3>
        <p><%= p.getDescripcion() %></p>
        <p class="price">S/ <%= p.getPrecio() %></p>
        <p>Stock: <%= p.getStock() %></p>
        <form action="CarritoController" method="post">
            <input type="hidden" name="id_producto" value="<%= p.getIdProducto() %>">
            <button type="submit">Agregar al Carrito</button>
        </form>
    </div>
    <%
        }
    } else {
    %>
    <p>No hay productos disponibles en este momento.</p>
    <%
        }
    %>
</div>

</body>
</html>