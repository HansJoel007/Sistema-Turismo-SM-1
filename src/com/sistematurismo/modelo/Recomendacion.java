// src/com/sistematurismo/modelo/Recomendacion.java
package com.sistematurismo.modelo;

import java.io.Serializable;
import com.sistematurismo.modelo.interfaces.IGestionable;

public class Recomendacion implements Serializable, IGestionable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int turistaId;
    private String tipo;        // "DESTINO", "EVENTO", "RUTA"
    private int referenciaId;
    private String mensaje;

    public Recomendacion(){}

    public Recomendacion(int id, int turistaId, String tipo,
                         int referenciaId, String mensaje) {
        this.id = id;
        this.turistaId = turistaId;
        this.tipo = tipo;
        this.referenciaId = referenciaId;
        this.mensaje = mensaje;
    }

    @Override public int getId(){ return id; }
    @Override public void setId(int id){ this.id = id; }
    public int getTuristaId(){ return turistaId; }
    public void setTuristaId(int turistaId){ this.turistaId = turistaId; }
    public String getTipo(){ return tipo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
    public int getReferenciaId(){ return referenciaId; }
    public void setReferenciaId(int referenciaId){ this.referenciaId = referenciaId; }
    public String getMensaje(){ return mensaje; }
    public void setMensaje(String mensaje){ this.mensaje = mensaje; }
}
