// src/com/sistematurismo/control/AdministradorController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Administrador;
import com.sistematurismo.servicio.AdministradorService;
import java.util.List;

public class AdministradorController {

    private final AdministradorService service;

    public AdministradorController(AdministradorService service) {
        this.service = service;
    }

    public void registrar(Administrador a) throws Exception { service.registrar(a); }

    public List<Administrador> listar() throws Exception { return service.listar(); }
}
