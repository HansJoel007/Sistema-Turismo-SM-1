// src/com/sistematurismo/modelo/Ruta.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;
import com.sistematurismo.modelo.interfaces.IRecomendable;

public class Ruta implements Serializable, IGestionable, IRecomendable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String origen;
    private String destino;
    private double distanciaKm;
    private String tiempoEstimado;

    public Ruta(){}

    public Ruta(int id, String origen, String destino,
                double distanciaKm, String tiempoEstimado){
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.tiempoEstimado = tiempoEstimado;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }

    public String getOrigen(){ return origen; }
    public void setOrigen(String origen){ this.origen = origen; }
    public String getDestino(){ return destino; }
    public void setDestino(String destino){ this.destino = destino; }
    public double getDistanciaKm(){ return distanciaKm; }
    public void setDistanciaKm(double distanciaKm){ this.distanciaKm = distanciaKm; }
    public String getTiempoEstimado(){ return tiempoEstimado; }
    public void setTiempoEstimado(String tiempoEstimado){ this.tiempoEstimado = tiempoEstimado; }

    @Override public String tipoRecomendable(){ return "RUTA"; }
    @Override public String resumenRecomendable(){
        return "Ruta: " + origen + " → " + destino + " (" +
                distanciaKm + " km, " + tiempoEstimado + ")";
    }
}
