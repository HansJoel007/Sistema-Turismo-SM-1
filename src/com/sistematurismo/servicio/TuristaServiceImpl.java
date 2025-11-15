// src/com/sistematurismo/servicio/TuristaServiceImpl.java
package com.sistematurismo.servicio;

import com.sistematurismo.dao.TuristaDAO;
import com.sistematurismo.modelo.Turista;

import java.util.List;

public class TuristaServiceImpl implements TuristaService {

    private final TuristaDAO turistaDAO;

    public TuristaServiceImpl(TuristaDAO turistaDAO) {
        this.turistaDAO = turistaDAO;
    }

    @Override
    public void registrar(Turista t) throws Exception {
        turistaDAO.guardar(t);
    }

    @Override
    public List<Turista> listar() throws Exception {
        return turistaDAO.listar();
    }
}
