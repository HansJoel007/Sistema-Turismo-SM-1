// src/com/sistematurismo/modelo/Transporte.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;

public class Transporte implements Serializable, IGestionable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String tipo;
    private int capacidad;
    private String horario;
    private int rutaAsociadaId;

    public Transporte(){}

    public Transporte(int id, String tipo, int capacidad, String horario, int rutaAsociadaId){
        this.id = id; this.tipo = tipo; this.capacidad = capacidad;
        this.horario = horario; this.rutaAsociadaId = rutaAsociadaId;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public String getTipo(){ return tipo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
    public int getCapacidad(){ return capacidad; }
    public void setCapacidad(int capacidad){ this.capacidad = capacidad; }
    public String getHorario(){ return horario; }
    public void setHorario(String horario){ this.horario = horario; }
    public int getRutaAsociadaId(){ return rutaAsociadaId; }
    public void setRutaAsociadaId(int rutaAsociadaId){ this.rutaAsociadaId = rutaAsociadaId; }
}
