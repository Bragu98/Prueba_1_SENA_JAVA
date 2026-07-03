package com.mycompany.prueba1.dao;

import com.mycompany.prueba1.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Cambia "prueba1" por el nombre real de tu base de datos si es diferente
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/prueba1", "root", "Colombia.123");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setClave(rs.getString("clave"));
                lista.add(u);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public void insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, clave) VALUES (?, ?)";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getClave());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public Usuario consultarPorId(int id) {
        Usuario u = null;
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNombre(rs.getString("nombre"));
                    u.setClave(rs.getString("clave"));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return u;
    }

    public void actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre = ?, clave = ? WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getClave());
            ps.setInt(3, u.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}