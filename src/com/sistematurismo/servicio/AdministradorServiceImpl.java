// src/com/sistematurismo/servicio/AdministradorServiceImpl.java
package com.sistematurismo.servicio;

import com.sistematurismo.dao.AdministradorDAO;
import com.sistematurismo.modelo.Administrador;

import java.util.List;

public class AdministradorServiceImpl implements AdministradorService {

    private final AdministradorDAO administradorDAO;

    public AdministradorServiceImpl(AdministradorDAO administradorDAO) {
        this.administradorDAO = administradorDAO;
    }

    @Override
    public void registrar(Administrador a) throws Exception {
        administradorDAO.guardar(a);
    }

    @Override
    public List<Administrador> listar() throws Exception {
        return administradorDAO.listar();
    }
}
