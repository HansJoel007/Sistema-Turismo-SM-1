// src/com/sistematurismo/control/ReporteController.java
package com.sistematurismo.control;

import com.sistematurismo.servicio.ReporteService;

public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    public String generar(String tipo) {
        return service.generar(tipo);
    }
}
