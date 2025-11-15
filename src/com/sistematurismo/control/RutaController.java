// src/com/sistematurismo/control/RutaController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Ruta;
import com.sistematurismo.servicio.RutaService;
import java.util.List;

public class RutaController {

    private final RutaService service;

    public RutaController(RutaService service) {
        this.service = service;
    }

    public void guardar(Ruta r) throws Exception { service.guardar(r); }
    public void actualizar(Ruta r) throws Exception { service.actualizar(r); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public Ruta buscar(int id) throws Exception { return service.buscar(id); }
    public List<Ruta> listar() throws Exception { return service.listar(); }
}
