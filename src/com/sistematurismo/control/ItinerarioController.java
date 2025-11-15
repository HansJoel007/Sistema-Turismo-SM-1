// src/com/sistematurismo/control/ItinerarioController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Itinerario;
import com.sistematurismo.servicio.ItinerarioService;
import java.util.List;

public class ItinerarioController {

    private final ItinerarioService service;

    public ItinerarioController(ItinerarioService service) {
        this.service = service;
    }

    public void guardar(Itinerario i) throws Exception { service.guardar(i); }
    public void actualizar(Itinerario i) throws Exception { service.actualizar(i); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public Itinerario buscar(int id) throws Exception { return service.buscar(id); }
    public List<Itinerario> listar() throws Exception { return service.listar(); }
    public Itinerario clonar(Itinerario i) throws Exception { return service.clonar(i); }
}
