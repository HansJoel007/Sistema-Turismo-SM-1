// src/com/sistematurismo/modelo/Clima.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;

public class Clima implements Serializable, IGestionable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int destinoId;
    private double temperatura;
    private String estado;
    private String fecha;

    public Clima(){}

    public Clima(int id, int destinoId, double temperatura, String estado, String fecha) {
        this.id = id;
        this.destinoId = destinoId;
        this.temperatura = temperatura;
        this.estado = estado;
        this.fecha = fecha;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public int getDestinoId(){ return destinoId; }
    public void setDestinoId(int destinoId){ this.destinoId = destinoId; }
    public double getTemperatura(){ return temperatura; }
    public void setTemperatura(double temperatura){ this.temperatura = temperatura; }
    public String getEstado(){ return estado; }
    public void setEstado(String estado){ this.estado = estado; }
    public String getFecha(){ return fecha; }
    public void setFecha(String fecha){ this.fecha = fecha; }
}
