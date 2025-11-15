// src/com/sistematurismo/modelo/DestinoTuristico.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;
import com.sistematurismo.modelo.interfaces.IRecomendable;

public class DestinoTuristico implements Serializable, IGestionable, IRecomendable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String ubicacion;
    private String descripcion;
    private String actividades;

    public DestinoTuristico(){}

    public DestinoTuristico(int id, String nombre, String ubicacion,
                            String descripcion, String actividades){
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.descripcion = descripcion;
        this.actividades = actividades;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public String getUbicacion(){ return ubicacion; }
    public void setUbicacion(String ubicacion){ this.ubicacion = ubicacion; }
    public String getDescripcion(){ return descripcion; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }
    public String getActividades(){ return actividades; }
    public void setActividades(String actividades){ this.actividades = actividades; }

    @Override public String tipoRecomendable(){ return "DESTINO"; }
    @Override public String resumenRecomendable(){
        return "Destino: " + nombre + " (" + ubicacion + ")";
    }
}
