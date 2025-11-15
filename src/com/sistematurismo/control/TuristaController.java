// src/com/sistematurismo/control/TuristaController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Turista;
import com.sistematurismo.servicio.TuristaService;
import java.util.List;

public class TuristaController {

    private final TuristaService service;

    public TuristaController(TuristaService service) {
        this.service = service;
    }

    public void registrar(Turista t) throws Exception { service.registrar(t); }

    public List<Turista> listar() throws Exception { return service.listar(); }
}
