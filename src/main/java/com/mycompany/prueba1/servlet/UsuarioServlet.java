package com.mycompany.prueba1.servlet;

import com.mycompany.prueba1.modelo.Usuario;
import com.mycompany.prueba1.service.UsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {
    private final UsuarioService service = new UsuarioService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if (accion == null || accion.equalsIgnoreCase("listar")) {
            List<Usuario> lista = service.listar();
            request.setAttribute("usuarios", lista); 
            request.getRequestDispatcher("listar.jsp").forward(request, response);
        } 
        else if (accion.equalsIgnoreCase("Guardar Usuario")) {
            Usuario u = new Usuario();
            u.setNombre(request.getParameter("txtNombre"));
            u.setClave(request.getParameter("txtClave"));
            service.insertar(u);
            response.sendRedirect("UsuarioServlet?accion=listar"); // Evita pantalla en blanco
        } 
        else if (accion.equalsIgnoreCase("editar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Usuario u = service.listarId(id);
            request.setAttribute("user", u);
            request.getRequestDispatcher("editar.jsp").forward(request, response);
        } 
        else if (accion.equalsIgnoreCase("Actualizar")) {
            Usuario u = new Usuario();
            u.setId(Integer.parseInt(request.getParameter("txtId")));
            u.setNombre(request.getParameter("txtNombre"));
            u.setClave(request.getParameter("txtClave"));
            service.actualizar(u);
            response.sendRedirect("UsuarioServlet?accion=listar");
        } 
        else if (accion.equalsIgnoreCase("eliminar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            service.eliminar(id);
            response.sendRedirect("UsuarioServlet?accion=listar");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}