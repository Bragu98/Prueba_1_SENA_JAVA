<%@page import="com.mycompany.prueba1.modelo.Usuario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Usuarios Registrados</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <div class="container mt-4">
            <div class="card shadow">
                <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                    <h3 class="m-0">Usuarios Registrados</h3>
                    <a href="index.jsp" class="btn btn-light btn-sm">Nuevo usuario</a>
                </div>
                <div class="card-body p-0">
                    <table class="table table-hover m-0">
                        <thead class="table-dark">
                            <tr>
                                <th class="px-4">ID</th>
                                <th>Nombre</th>
                                <th>Clave</th>
                                <th class="text-center">Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                List<Usuario> lista = (List<Usuario>) request.getAttribute("usuarios");
                                if (lista != null) {
                                    for (Usuario u : lista) {
                            %>
                            <tr>
                                <td class="px-4"><%= u.getId() %></td>
                                <td><%= u.getNombre() %></td>
                                <td><%= u.getClave() %></td>
                                <td class="text-center">
                                    <a href="UsuarioServlet?accion=editar&id=<%= u.getId() %>" class="btn btn-warning btn-sm">Editar</a>
                                    <a href="UsuarioServlet?accion=eliminar&id=<%= u.getId() %>" class="btn btn-danger btn-sm">Eliminar</a>
                                </td>
                            </tr>
                            <%      } 
                                } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </body>
</html>