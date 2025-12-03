<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Sistema - Paula Producciones</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2>Bienvenido a Paula Producciones</h2>

<c:choose>
    <c:when test="${empty sessionScope.usuario}">
        <a href="login.jsp" class="btn btn-primary">Iniciar Sesión</a>
        <a href="registro.jsp" class="btn btn-secondary">Registrarse</a>
    </c:when>
    <c:otherwise>
        <p>Hola, <strong>${usuario.nombre}</strong> (Rol ID: ${usuario.idRol})</p>

        <c:if test="${usuario.idRol == 2}">
            <a href="ProductoController?action=listar">Tienda</a> |
            <a href="CarritoController?action=ver">Carrito</a> |
        </c:if>

        <c:if test="${usuario.idRol == 1}">
            <a href="ProductoController?action=admin">Administrar Productos</a> |
        </c:if>

        <c:if test="${usuario.idRol == 3}">
            <a href="ProductoController?action=admin">Admin Productos</a> |
            <a href="TicketController?action=listar">Tickets</a> |
        </c:if>

        <a href="LogoutController" class="btn btn-danger btn-sm">Cerrar Sesión</a>
    </c:otherwise>
</c:choose>

</body>
</html>