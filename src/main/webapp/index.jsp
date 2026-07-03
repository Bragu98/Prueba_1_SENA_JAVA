<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registro de Usuarios</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <div class="container mt-5">
            <div class="row justify-content-center">
                <div class="col-md-5">
                    <div class="card shadow">
                        <div class="card-header bg-primary text-white text-center">
                            <h4 class="m-0">Registro de Usuarios</h4>
                        </div>
                        <div class="card-body">
                            <form action="UsuarioServlet" method="POST">
                                <div class="mb-3">
                                    <label class="form-label">Nombre de Usuario:</label>
                                    <input type="text" name="txtNombre" class="form-control" placeholder="Ej: Brayan Guecha" required>
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">Clave:</label>
                                    <input type="password" name="txtClave" class="form-control" placeholder="Ingrese su clave" required>
                                </div>
                                <div class="d-grid gap-2">
                                    <button type="submit" name="accion" value="Guardar Usuario" class="btn btn-success">
                                        Guardar Usuario
                                    </button>
                                    <a href="UsuarioServlet?accion=listar" class="btn btn-outline-secondary">
                                        Ver Lista de Usuarios
                                    </a>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>