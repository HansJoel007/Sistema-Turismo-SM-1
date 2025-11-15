// src/com/sistematurismo/control/TransporteController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Transporte;
import com.sistematurismo.servicio.TransporteService;
import java.util.List;

public class TransporteController {

    private final TransporteService service;

    public TransporteController(TransporteService service) {
        this.service = service;
    }

    public void guardar(Transporte t) throws Exception { service.guardar(t); }
    public void actualizar(Transporte t) throws Exception { service.actualizar(t); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public Transporte buscar(int id) throws Exception { return service.buscar(id); }
    public List<Transporte> listar() throws Exception { return service.listar(); }
}
