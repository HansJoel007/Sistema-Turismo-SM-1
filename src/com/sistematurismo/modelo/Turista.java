// src/com/sistematurismo/modelo/Turista.java
package com.sistematurismo.modelo;

public class Turista extends Usuario {
    private static final long serialVersionUID = 1L;

    private int edad;
    private String destinoPreferido;

    public Turista() {
        this.rol = "TURISTA";
    }

    public Turista(int id, String username, String password, String nombre,
                   int edad, String destinoPreferido) {
        super(id, username, password, nombre, "TURISTA");
        this.edad = edad;
        this.destinoPreferido = destinoPreferido;
    }

    public int getEdad(){ return edad; }
    public void setEdad(int edad){ this.edad = edad; }
    public String getDestinoPreferido(){ return destinoPreferido; }
    public void setDestinoPreferido(String destinoPreferido){ this.destinoPreferido = destinoPreferido; }
}
