<%--
  Created by IntelliJ IDEA.
  User: RAI2025
  Date: 17/11/2025
  Time: 9:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Login - Paula Producciones</title>

    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body>

<%@ include file="components/navbar.jsp" %>

<div class="container mt-5">

    <div class="row justify-content-center">
        <div class="col-md-5">

            <div class="card shadow">
                <div class="card-body">

                    <h3 class="text-center">Iniciar Sesión</h3>
                    <hr>

                    <form action="LoginController" method="post">

                        <div class="mb-3">
                            <label>Correo:</label>
                            <input type="email" name="correo" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label>Contraseña:</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>

                        <button class="btn w-100" style="background:#6a1b9a;color:white;">
                            Entrar
                        </button>

                    </form>

                    <p class="text-center mt-3">
                        ¿No tienes cuenta? <a href="registro.jsp">Regístrate aquí</a>
                    </p>

                </div>
            </div>

        </div>
    </div>

</div>

</body>
</html>

