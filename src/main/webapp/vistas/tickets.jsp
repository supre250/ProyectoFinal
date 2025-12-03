<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- FALTABA ESTA LÍNEA VITAL: --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Mis Tickets</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">

<h2>Mis Tickets</h2>

<form action="TicketController" method="post"> <%-- Corregido action a TicketController --%>
    <input type="hidden" name="action" value="crear"> <%-- Agregado para que el controlador sepa qué hacer --%>

    <div class="mb-3">
        <label>Título:</label>
        <input type="text" name="titulo" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Descripción:</label>
        <textarea name="descripcion" class="form-control" required></textarea>
    </div>
    <button type="submit" class="btn btn-primary">Crear ticket</button>
</form>

<hr>

<table class="table table-bordered">
    <thead>
    <tr>
        <th>Titulo</th>
        <th>Estado</th>
        <th>Fecha</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="t" items="${tickets}">
        <tr>
            <td>${t.titulo}</td>
            <td>${t.estado}</td>
            <td>${t.fechaCreacion}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>