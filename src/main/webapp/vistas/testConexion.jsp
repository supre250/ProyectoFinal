<%--
  Created by IntelliJ IDEA.
  User: RAI2025
  Date: 17/11/2025
  Time: 9:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Prueba de Conexión</title>

    <style>
        body{
            font-family: Arial, sans-serif;
            background: #f2f2f2;
            padding: 40px;
            text-align: center;
        }
        .cuadro{
            background: white;
            width: 400px;
            margin: auto;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.1);
        }
        .ok{
            color: green;
            font-weight: bold;
        }
        .error{
            color: red;
            font-weight: bold;
        }
    </style>

</head>
<body>

<div class="cuadro">
    <h2>Prueba de Conexión</h2>

    <p class="<%= request.getAttribute("mensaje").toString().contains("✔") ? "ok" : "error" %>">
        <%= request.getAttribute("mensaje") %>
    </p>

</div>

</body>
</html>

