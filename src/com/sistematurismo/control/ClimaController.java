// src/com/sistematurismo/control/ClimaController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Clima;
import com.sistematurismo.servicio.ClimaService;
import java.util.List;

public class ClimaController {

    private final ClimaService service;

    public ClimaController(ClimaService service) {
        this.service = service;
    }

    public void guardar(Clima c) throws Exception { service.guardar(c); }
    public List<Clima> listarPorDestino(int destinoId) throws Exception {
        return service.listarPorDestino(destinoId);
    }
}
