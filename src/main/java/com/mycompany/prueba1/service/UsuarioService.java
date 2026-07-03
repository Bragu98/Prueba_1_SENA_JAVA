package com.mycompany.prueba1.service;

import com.mycompany.prueba1.dao.UsuarioDAO;
import com.mycompany.prueba1.modelo.Usuario;
import java.util.List;

public class UsuarioService {
    private final UsuarioDAO dao = new UsuarioDAO();

    public List<Usuario> listar() {
        return dao.listar();
    }

    public void insertar(Usuario u) {
        dao.insertar(u);
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }

    // ESTE ES EL MÉTODOS QUE EL SERVLET NECESITA Y QUE ESTABA CAUSANDO EL ERROR
    // Llama al método consultarPorId de tu DAO
    public Usuario listarId(int id) {
        return dao.consultarPorId(id); 
    }

    public void actualizar(Usuario u) {
        dao.actualizar(u);
    }
}