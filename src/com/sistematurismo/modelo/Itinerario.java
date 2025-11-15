package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;

public class Itinerario implements Serializable, IGestionable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private int turistaId;          // 1 Itinerario -> 1 Turista
    private int rutaId;             // 1 Itinerario -> 1 Ruta
    private String destinosTexto;   // destinos separados por comas (simple)

    public Itinerario(){}

    public Itinerario(int id, String nombre, int turistaId, int rutaId, String destinosTexto){
        this.id = id; this.nombre = nombre; this.turistaId = turistaId;
        this.rutaId = rutaId; this.destinosTexto = destinosTexto;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public int getTuristaId(){ return turistaId; }
    public void setTuristaId(int turistaId){ this.turistaId = turistaId; }
    public int getRutaId(){ return rutaId; }
    public void setRutaId(int rutaId){ this.rutaId = rutaId; }
    public String getDestinosTexto(){ return destinosTexto; }
    public void setDestinosTexto(String destinosTexto){ this.destinosTexto = destinosTexto; }

    // Patrón Prototype SIN interfaz (como en tu diagrama)
    public Itinerario clonar() {
        Itinerario copia = new Itinerario();
        copia.id = 0; // id nuevo al persistir
        copia.nombre = this.nombre + " (copia)";
        copia.turistaId = this.turistaId;
        copia.rutaId = this.rutaId;
        copia.destinosTexto = this.destinosTexto;
        return copia;
    }
}
