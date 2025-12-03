<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Factura #${idFactura}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        @media print {
            .no-print { display: none !important; }
            .container { max-width: 100% !important; padding: 0 !important; }
            body { background: white !important; }
        }
        .factura-header { border-bottom: 2px solid #000; padding-bottom: 10px; margin-bottom: 20px; }
    </style>
</head>
<body>
<div class="container mt-4">
    <div class="factura-header">
        <h2 class="text-center">FACTURA</h2>
        <p class="text-center"><strong>ID:</strong> ${idFactura}</p>
    </div>

    <div class="row">
        <div class="col-md-6">
            <h5>Cliente</h5>
            <p><strong>Nombre:</strong> ${usuario.nombre}</p>
            <p><strong>Correo:</strong> ${usuario.correo}</p>
        </div>
        <div class="col-md-6 text-end">
            <h5>Fecha</h5>
            <p>${fechaFactura}</p>
        </div>
    </div>

    <h5 class="mt-4">Detalles de la Compra</h5>
    <table class="table table-bordered">
        <thead class="table-light">
        <tr>
            <th>Producto</th>
            <th>Cantidad</th>
            <th>Precio Unit.</th>
            <th>Subtotal</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${listaCarrito}">
            <tr>
                <td>${item.itemProducto.nombre}</td>
                <td>${item.cantidad}</td>
                <td>S/ <fmt:formatNumber value="${item.itemProducto.precio}" maxFractionDigits="2"/></td>
                <td>S/ <fmt:formatNumber value="${item.itemProducto.precio * item.cantidad}" maxFractionDigits="2"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <div class="row justify-content-end mt-3">
        <div class="col-md-5">
            <table class="table table-sm">
                <tr>
                    <th>Subtotal:</th>
                    <td class="text-end">S/ <fmt:formatNumber value="${subtotal}" maxFractionDigits="2"/></td>
                </tr>
                <tr>
                    <th>IVA (12%):</th>
                    <td class="text-end">S/ <fmt:formatNumber value="${iva}" maxFractionDigits="2"/></td>
                </tr>
                <tr class="table-active">
                    <th>Total:</th>
                    <td class="text-end"><strong>S/ <fmt:formatNumber value="${total}" maxFractionDigits="2"/></strong></td>
                </tr>
            </table>
        </div>
    </div>

    <!-- ✅ BOTÓN DE IMPRESIÓN (solo visible en pantalla) -->
    <div class="text-center no-print mt-4 mb-4">
        <button onclick="window.print()" class="btn btn-primary btn-lg">
            🖨️ Imprimir / Guardar como PDF
        </button>
        <br><br>
        <a href="Controlador?accion=Home" class="btn btn-success">Seguir Comprando</a>
        <a href="vistas/cliente/carrito.jsp" class="btn btn-secondary">Ver Carrito</a>
    </div>
</div>

<script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>
</body>
</html>