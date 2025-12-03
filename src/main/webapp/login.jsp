<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login - Tienda</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex justify-content-center align-items-center vh-100 bg-light">

<div class="card p-4 shadow" style="width: 350px;">
    <h2 class="text-center mb-4">Iniciar Sesión</h2>

    <form action="LoginController" method="post">
        <div class="mb-3">
            <label class="form-label">Correo:</label>
            <input type="text" name="correo" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Contraseña:</label>
            <input type="password" name="password" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary w-100">Ingresar</button>
    </form>

    <%-- Uso de c:if en lugar de scriptlet --%>
    <c:if test="${not empty error}">
        <div class="alert alert-danger mt-3" role="alert">
                ${error}
        </div>
    </c:if>

    <div class="text-center mt-3">
        <a href="registro.jsp">Crear cuenta nueva</a>
    </div>
</div>

</body>
</html>