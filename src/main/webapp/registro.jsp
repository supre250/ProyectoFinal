<%@ page contentType="text/html;charset=UTF-8" language="java" import="models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro</title>
</head>
<body>

<h2>Crear Cuenta</h2>

<form action="RegistroController" method="post">

    <label>Nombre:</label><br>
    <input type="text" name="nombre" required><br><br>

    <label>Correo:</label><br>
    <input type="email" name="correo" required><br><br>

    <label>Teléfono:</label><br>
    <input type="text" name="telefono"><br><br>

    <label>Dirección:</label><br>
    <textarea name="direccion"></textarea><br><br>

    <label>Contraseña:</label><br>
    <input type="password" name="password" required><br><br>

    <%-- Los roles vienen desde la BD. Controlador debe enviarlos como "listaRoles" --%>
    <label>Rol:</label><br>
    <select name="id_rol">
        <%
            List<Modelo.Rol> roles = (List<Modelo.Rol>) request.getAttribute("listaRoles");
            if (roles != null) {
                for (Modelo.Rol r : roles) {
        %>
        <option value="<%= r.getId_rol() %>"><%= r.getNombre() %></option>
        <%      }
        }
        %>
    </select><br><br>

    <button type="submit">Registrarse</button>
</form>

<%
    String mensaje = (String) request.getAttribute("mensaje");
    if(mensaje != null){
%>
<p style="color:green;"><%= mensaje %></p>
<% } %>

</body>
</html>
