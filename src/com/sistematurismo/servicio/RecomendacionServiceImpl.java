package com.sistematurismo.servicio;

import com.sistematurismo.dao.RecomendacionDAO;
import com.sistematurismo.modelo.Recomendacion;
import java.util.List;

public class RecomendacionServiceImpl implements RecomendacionService {
    private final RecomendacionDAO dao;
    public RecomendacionServiceImpl(RecomendacionDAO dao){ this.dao = dao; }
    @Override public void guardar(Recomendacion r) throws Exception { dao.guardar(r); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public List<Recomendacion> listarPorTurista(int turistaId) throws Exception { return dao.listarPorTurista(turistaId); }
}
