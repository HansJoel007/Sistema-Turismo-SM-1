// src/com/sistematurismo/modelo/Evento.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;
import com.sistematurismo.modelo.interfaces.IRecomendable;

public class Evento implements Serializable, IGestionable, IRecomendable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String lugar;
    private String fecha;
    private String hora;
    private String descripcion;

    public Evento(){}

    public Evento(int id, String nombre, String lugar,
                  String fecha, String hora, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.lugar = lugar;
        this.fecha = fecha;
        this.hora = hora;
        this.descripcion = descripcion;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public String getLugar(){ return lugar; }
    public void setLugar(String lugar){ this.lugar = lugar; }
    public String getFecha(){ return fecha; }
    public void setFecha(String fecha){ this.fecha = fecha; }
    public String getHora(){ return hora; }
    public void setHora(String hora){ this.hora = hora; }
    public String getDescripcion(){ return descripcion; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }

    @Override public String tipoRecomendable(){ return "EVENTO"; }
    @Override public String resumenRecomendable(){
        return "Evento: " + nombre + " en " + lugar + " (" + fecha + " " + hora + ")";
    }
}
