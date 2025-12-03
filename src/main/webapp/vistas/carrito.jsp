<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %> <%-- Necesario para formatear moneda --%>

<!DOCTYPE html>
<html>
<head>
    <title>Tu Carrito</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h2 class="mb-4">Carrito de Compras</h2>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>Producto</th>
            <th>Precio</th>
            <th>Cantidad</th>
            <th>Subtotal</th>
            <th>Acción</th>
        </tr>
        </thead>
        <tbody>
        <c:set var="total" value="0" />
        <c:forEach var="c" items="${listaCarrito}">
            <tr>
                <td>${c.itemProducto.nombre}</td>
                <td>$ ${c.itemProducto.precio}</td>
                <td>${c.cantidad}</td>
                <td>$ ${c.itemProducto.precio * c.cantidad}</td>
                <td>
                        <%-- CORREGIDO: Apuntar a CarritoController --%>
                    <a href="CarritoController?action=eliminar&id=${c.itemProducto.idProducto}" class="btn btn-danger btn-sm">Eliminar</a>
                </td>
            </tr>
            <c:set var="total" value="${total + (c.itemProducto.precio * c.cantidad)}" />
        </c:forEach>
        </tbody>
    </table>

    <div class="row mt-4">
        <div class="col-md-6">
            <h4>Total a Pagar: <span class="text-primary">$ <fmt:formatNumber value="${total}" maxFractionDigits="2"/></span></h4>
        </div>
        <div class="col-md-6 text-end">
            <a href="ProductoController?action=listar" class="btn btn-secondary">Seguir Comprando</a>

            <a href="FacturaController?action=generar" class="btn btn-success">
                <i class="fas fa-check"></i> Finalizar Compra
            </a>
        </div>
    </div>
</div>
</body>
</html>