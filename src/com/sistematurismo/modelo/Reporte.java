// src/com/sistematurismo/modelo/Reporte.java
package com.sistematurismo.modelo;

import java.io.Serializable;

public abstract class Reporte implements Serializable {
    private static final long serialVersionUID = 1L;

    protected final String titulo;

    protected Reporte(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo(){ return titulo; }

    public abstract String generar();
}
