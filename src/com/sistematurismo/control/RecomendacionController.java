// src/com/sistematurismo/control/RecomendacionController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Recomendacion;
import com.sistematurismo.servicio.RecomendacionService;
import java.util.List;

public class RecomendacionController {

    private final RecomendacionService service;

    public RecomendacionController(RecomendacionService service) {
        this.service = service;
    }

    public void guardar(Recomendacion r) throws Exception { service.guardar(r); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public List<Recomendacion> listarPorTurista(int turistaId) throws Exception {
        return service.listarPorTurista(turistaId);
    }
}
