package com.mycompany.prueba1.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    Connection con;
    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Verifica que tu DB se llame prueba1 y tu clave sea correcta
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/prueba1", "root", "Colombia.123");
        } catch (Exception e) {
            System.err.println("Error de conexión: " + e);
        }
        return con;
    }
}