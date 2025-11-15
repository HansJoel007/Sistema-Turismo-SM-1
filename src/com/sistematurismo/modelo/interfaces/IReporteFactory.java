package com.sistematurismo.modelo.interfaces;

import com.sistematurismo.modelo.Reporte;

public interface IReporteFactory {
    Reporte crearReporte(String tipo); // "usuarios", "destinos", "rutas", "eventos"
}
