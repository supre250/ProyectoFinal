<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Iniciar Sesión</h2>

<form action="LoginController" method="post">
    <label>Nombre de Usuario:</label><br>
    <input type="text" name="nombre_usuario" required><br><br>

    <label>Contraseña:</label><br>
    <input type="password" name="password" required><br><br>

    <button type="submit">Ingresar</button>
</form>

<%-- Mostrar mensaje desde el controlador --%>
<%
    String error = (String) request.getAttribute("error");
    if(error != null){
%>
<p style="color:red;"><%= error %></p>
<% } %>

<br>
<a href="registro.jsp">Crear cuenta</a>

</body>
</html>