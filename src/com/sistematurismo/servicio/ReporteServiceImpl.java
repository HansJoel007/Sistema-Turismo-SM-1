// src/com/sistematurismo/servicio/ReporteServiceImpl.java
package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Reporte;
import com.sistematurismo.modelo.ReporteFactory;

public class ReporteServiceImpl implements ReporteService {

    private final ReporteFactory factory;

    public ReporteServiceImpl(ReporteFactory factory) {
        this.factory = factory;
    }

    @Override
    public String generar(String tipo) {
        Reporte r = factory.crearReporte(tipo);
        return (r == null) ? "Tipo de reporte no reconocido." : r.generar();
    }
}
