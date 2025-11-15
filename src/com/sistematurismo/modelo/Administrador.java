// src/com/sistematurismo/modelo/Administrador.java
package com.sistematurismo.modelo;

public class Administrador extends Usuario {
    private static final long serialVersionUID = 1L;

    private String tipo; // "Administrador General", etc.

    public Administrador() {
        this.rol = "ADMIN";
    }

    public Administrador(int id, String username, String password, String nombre, String tipo) {
        super(id, username, password, nombre, "ADMIN");
        this.tipo = tipo;
    }

    public String getTipo(){ return tipo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
}
