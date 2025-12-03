<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${empty sessionScope.usuario}">
    <c:redirect url="login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <title>Sistema de Gestión</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand" href="#">Sistema V1</a>
        <div class="d-flex text-white align-items-center">
            <span class="me-3">Hola, ${usuario.nombre} (${usuario.idRol == 1 ? 'Admin' : (usuario.idRol == 3 ? 'Soporte' : 'Cliente')})</span>

            <c:if test="${usuario.idRol == 1 || usuario.idRol == 3}">
                <a href="ProductoController?action=nuevo" class="btn btn-primary btn-sm me-2">+ Nuevo Producto</a>
                <a href="UsuarioController?action=listar" class="btn btn-info btn-sm me-2">Gestionar Clientes</a>
            </c:if>

            <c:if test="${usuario.idRol == 2 || usuario.idRol == 3}">
                <a href="CarritoController?action=ver" class="btn btn-warning btn-sm me-2">Carrito</a>
            </c:if>

            <a href="LogoutController" class="btn btn-danger btn-sm">Salir</a>
        </div>
    </div>
</nav>

<div class="container">
    <div class="row">
        <c:forEach var="p" items="${productos}">
            <div class="col-md-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div style="height:180px; overflow:hidden; display:flex; align-items:center; justify-content:center;">
                            <%-- Asegúrate que la carpeta sea 'img' o 'images' consistentemente --%>
                        <img src="images/${p.imagen}" style="max-height:100%; max-width:100%;">
                    </div>
                    <div class="card-body">
                        <h5>${p.nombre}</h5>
                        <p class="text-muted small">${p.descripcion}</p>
                        <h5 class="text-success">$ ${p.precio}</h5>

                        <c:if test="${usuario.idRol == 2 || usuario.idRol == 3}">
                            <form action="CarritoController" method="POST" class="mb-2">
                                <input type="hidden" name="action" value="agregar">
                                <input type="hidden" name="id" value="${p.idProducto}">
                                <button class="btn btn-success w-100">Comprar</button>
                            </form>
                        </c:if>

                        <c:if test="${usuario.idRol == 1 || usuario.idRol == 3}">
                            <div class="d-flex gap-1">
                                <a href="ProductoController?action=editar&id=${p.idProducto}" class="btn btn-warning btn-sm w-50">Editar</a>
                                <a href="ProductoController?action=eliminar&id=${p.idProducto}" class="btn btn-danger btn-sm w-50" onclick="return confirm('¿Eliminar?');">Borrar</a>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

</body>
</html>