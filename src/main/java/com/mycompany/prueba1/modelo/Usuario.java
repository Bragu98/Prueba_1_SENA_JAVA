package com.mycompany.prueba1.modelo;

/**
 * Modelo para la entidad Usuario con nombre y clave.
 */
public class Usuario {
    private int id;
    private String nombre;
    private String clave;

    public Usuario() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
}