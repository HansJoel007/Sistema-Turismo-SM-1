// src/com/sistematurismo/control/EventoController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Evento;
import com.sistematurismo.servicio.EventoService;
import java.util.List;

public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    public void guardar(Evento e) throws Exception { service.guardar(e); }
    public void actualizar(Evento e) throws Exception { service.actualizar(e); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public Evento buscar(int id) throws Exception { return service.buscar(id); }
    public List<Evento> listar() throws Exception { return service.listar(); }
}
