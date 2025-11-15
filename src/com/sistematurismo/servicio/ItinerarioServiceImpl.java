package com.sistematurismo.servicio;

import com.sistematurismo.dao.ItinerarioDAO;
import com.sistematurismo.modelo.Itinerario;
import java.util.List;

public class ItinerarioServiceImpl implements ItinerarioService {
    private final ItinerarioDAO dao;
    public ItinerarioServiceImpl(ItinerarioDAO dao){ this.dao = dao; }
    @Override public void guardar(Itinerario i) throws Exception { dao.guardar(i); }
    @Override public void actualizar(Itinerario i) throws Exception { dao.actualizar(i); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public Itinerario buscar(int id) throws Exception { return dao.buscarPorId(id); }
    @Override public List<Itinerario> listar() throws Exception { return dao.listar(); }
    @Override public Itinerario clonar(Itinerario original) throws Exception { Itinerario c = original.clonar(); dao.guardar(c); return c; }
}
