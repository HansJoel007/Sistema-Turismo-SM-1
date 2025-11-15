// src/com/sistematurismo/modelo/SistemaTurismo.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SistemaTurismo implements Serializable {
    private static final long serialVersionUID = 1L;

    private static SistemaTurismo instancia;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<DestinoTuristico> destinos = new ArrayList<>();
    private final List<Ruta> rutas = new ArrayList<>();
    private final List<Transporte> transportes = new ArrayList<>();
    private final List<Evento> eventos = new ArrayList<>();
    private final List<Recomendacion> recomendaciones = new ArrayList<>();

    private SistemaTurismo(){}

    public static SistemaTurismo getInstancia() {
        if (instancia == null) {
            instancia = new SistemaTurismo();
        }
        return instancia;
    }

    public List<Usuario> getUsuarios(){ return usuarios; }
    public List<DestinoTuristico> getDestinos(){ return destinos; }
    public List<Ruta> getRutas(){ return rutas; }
    public List<Transporte> getTransportes(){ return transportes; }
    public List<Evento> getEventos(){ return eventos; }
    public List<Recomendacion> getRecomendaciones(){ return recomendaciones; }
}
