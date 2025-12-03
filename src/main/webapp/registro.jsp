<%@ page contentType="text/html;charset=UTF-8" language="java" import="models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro</title>
</head>
<body>

<h2>Registro</h2>

<form action="registro" method="post">
    Nombre: <input type="text" name="nombre"><br>
    Correo: <input type="email" name="correo"><br>
    Password: <input type="password" name="password"><br>
    Telefono: <input type="text" name="telefono"><br>
    Direccion: <input type="text" name="direccion"><br>
    <button type="submit">Registrar</button>
</form>

<p style="color:red">${error}</p>

<a href="login.jsp">Volver al login</a>

</body>
</html>

