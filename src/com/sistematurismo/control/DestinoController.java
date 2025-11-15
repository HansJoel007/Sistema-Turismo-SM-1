// src/com/sistematurismo/control/DestinoController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.DestinoTuristico;
import com.sistematurismo.servicio.DestinoTuristicoService;
import java.util.List;

public class DestinoController {

    private final DestinoTuristicoService service;

    public DestinoController(DestinoTuristicoService service) {
        this.service = service;
    }

    public void guardar(DestinoTuristico d) throws Exception { service.guardar(d); }
    public void actualizar(DestinoTuristico d) throws Exception { service.actualizar(d); }
    public void eliminar(int id) throws Exception { service.eliminar(id); }
    public DestinoTuristico buscar(int id) throws Exception { return service.buscar(id); }
    public List<DestinoTuristico> listar() throws Exception { return service.listar(); }
}
