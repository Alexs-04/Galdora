<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>
<head>
    <title>Gestión de Usuarios</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }

        table, th, td {
            border: 1px solid black;
        }

        th, td {
            padding: 10px;
        }

        form {
            margin-bottom: 20px;
        }

        .actions {
            display: flex;
            gap: 10px;
        }
    </style>

</head>
<body>

<h1>Gestión de Usuarios</h1>

<c:choose>

    <c:when test="${userToEdit != null}">
        <h2>Editar Usuario</h2>

        <form action="users" method="post">

            <input type="hidden"
                   name="action"
                   value="update">

            <input type="hidden"
                   name="id"
                   value="${userToEdit.id}">

            <label>Nombre:</label><br>

            <input type="text"
                   name="name"
                   value="${userToEdit.name}"
                   required>

            <br><br>

            <label>Teléfono:</label><br>

            <input type="text"
                   name="phone"
                   value="${userToEdit.numberPhone}"
                   required>

            <br><br>

            <button type="submit">
                Actualizar
            </button>

        </form>
    </c:when>

    <c:otherwise>

        <h2>Nuevo Usuario</h2>

        <form action="users" method="post">

            <input type="hidden"
                   name="action"
                   value="create">

            <label>Nombre:</label><br>

            <input type="text"
                   name="name"
                   required>

            <br><br>

            <label>Teléfono:</label><br>

            <input type="text"
                   name="phone"
                   required>

            <br><br>

            <button type="submit">
                Guardar
            </button>

        </form>

    </c:otherwise>

</c:choose>

<h2>Lista de Usuarios</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Teléfono</th>
        <th>Acciones</th>
    </tr>

    <c:forEach items="${users}"
               var="user">

        <tr>

            <td>${user.id}</td>

            <td>${user.name}</td>

            <td>${user.numberPhone}</td>

            <td class="actions">

                <form action="users"
                      method="get">

                    <input type="hidden"
                           name="action"
                           value="edit">

                    <input type="hidden"
                           name="id"
                           value="${user.id}">

                    <button type="submit">
                        Editar
                    </button>

                </form>

                <form action="users"
                      method="post">

                    <input type="hidden"
                           name="action"
                           value="delete">

                    <input type="hidden"
                           name="id"
                           value="${user.id}">

                    <button type="submit"
                            onclick="return confirm('¿Eliminar usuario?')">
                        Eliminar
                    </button>

                </form>

            </td>

        </tr>

    </c:forEach>
</table>

</body>
</html>
