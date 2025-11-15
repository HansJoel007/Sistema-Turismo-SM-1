package com.sistematurismo.servicio;

import com.sistematurismo.dao.ClimaDAO;
import com.sistematurismo.modelo.Clima;
import java.util.List;

public class ClimaServiceImpl implements ClimaService {
    private final ClimaDAO dao;
    public ClimaServiceImpl(ClimaDAO dao){ this.dao = dao; }
    @Override public void guardar(Clima c) throws Exception { dao.guardar(c); }
    @Override public List<Clima> listarPorDestino(int destinoId) throws Exception { return dao.listarPorDestino(destinoId); }
}
