// src/com/sistematurismo/modelo/Usuario.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;

public abstract class Usuario implements Serializable, IGestionable {
    private static final long serialVersionUID = 1L;

    protected int id;
    protected String username;
    protected String password;
    protected String nombre;
    protected String rol; // "TURISTA" o "ADMIN"

    public Usuario() {}

    public Usuario(int id, String username, String password, String nombre, String rol) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.rol = rol;
    }

    @Override public int getId() { return id; }
    @Override public void setId(int id) { this.id = id; }

    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }
    public String getPassword(){ return password; }
    public void setPassword(String password){ this.password = password; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public String getRol(){ return rol; }
    public void setRol(String rol){ this.rol = rol; }
}
