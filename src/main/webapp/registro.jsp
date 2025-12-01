<%--
  Created by IntelliJ IDEA.
  User: RAI2025
  Date: 17/11/2025
  Time: 9:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro - Paula Producciones</title>

    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body>

<%@ include file="components/navbar.jsp" %>

<div class="container mt-5">

    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-body">

                    <h3 class="text-center">Crear Cuenta</h3>
                    <hr>

                    <form action="RegistroController" method="post">

                        <div class="mb-2">
                            <label>Nombre:</label>
                            <input type="text" name="nombre" class="form-control" required>
                        </div>

                        <div class="mb-2">
                            <label>Correo:</label>
                            <input type="email" name="correo" class="form-control" required>
                        </div>

                        <div class="mb-2">
                            <label>Contraseña:</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>

                        <div class="mb-2">
                            <label>Teléfono:</label>
                            <input type="text" name="telefono" class="form-control">
                        </div>

                        <div class="mb-2">
                            <label>Dirección:</label>
                            <textarea name="direccion" class="form-control"></textarea>
                        </div>

                        <button class="btn w-100" style="background:#28a745;color:white;">
                            Registrar
                        </button>

                    </form>

                </div>
            </div>

        </div>
    </div>

</div>

</body>
</html>

