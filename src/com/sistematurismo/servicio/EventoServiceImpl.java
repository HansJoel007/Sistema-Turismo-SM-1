package com.sistematurismo.servicio;

import com.sistematurismo.dao.EventoDAO;
import com.sistematurismo.modelo.Evento;
import java.util.List;

public class EventoServiceImpl implements EventoService {
    private final EventoDAO dao;
    public EventoServiceImpl(EventoDAO dao){ this.dao = dao; }
    @Override public void guardar(Evento e) throws Exception { dao.guardar(e); }
    @Override public void actualizar(Evento e) throws Exception { dao.actualizar(e); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public Evento buscar(int id) throws Exception { return dao.buscarPorId(id); }
    @Override public List<Evento> listar() throws Exception { return dao.listar(); }
}
