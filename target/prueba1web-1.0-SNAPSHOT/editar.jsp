<%@page import="com.mycompany.prueba1.modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Editar Usuario</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <div class="container mt-5">
            <div class="row justify-content-center">
                <div class="col-md-5">
                    <div class="card shadow">
                        <div class="card-header bg-warning text-dark text-center">
                            <h4 class="m-0">Editar Usuario</h4>
                        </div>
                        <div class="card-body">
                            <%
                                Usuario u = (Usuario) request.getAttribute("user");
                                if (u != null) {
                            %>
                            <form action="UsuarioServlet" method="POST">
                                <input type="hidden" name="txtId" value="<%= u.getId() %>">
                                <div class="mb-3">
                                    <label class="form-label">Nombre:</label>
                                    <input type="text" name="txtNombre" class="form-control" value="<%= u.getNombre() %>" required>
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">Clave:</label>
                                    <input type="password" name="txtClave" class="form-control" value="<%= u.getClave() %>" required>
                                </div>
                                <div class="d-grid gap-2">
                                    <input type="submit" name="accion" value="Actualizar" class="btn btn-primary">
                                    <a href="UsuarioServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
                                </div>
                            </form>
                            <% } else { %>
                                <div class="alert alert-danger text-center">Error: No se cargaron los datos.</div>
                                <a href="UsuarioServlet?accion=listar" class="btn btn-primary d-block">Volver</a>
                            <% } %>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>