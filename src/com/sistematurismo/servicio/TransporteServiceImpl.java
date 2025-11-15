package com.sistematurismo.servicio;

import com.sistematurismo.dao.TransporteDAO;
import com.sistematurismo.modelo.Transporte;
import java.util.List;

public class TransporteServiceImpl implements TransporteService {
    private final TransporteDAO dao;
    public TransporteServiceImpl(TransporteDAO dao){ this.dao = dao; }
    @Override public void guardar(Transporte t) throws Exception { dao.guardar(t); }
    @Override public void actualizar(Transporte t) throws Exception { dao.actualizar(t); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public Transporte buscar(int id) throws Exception { return dao.buscarPorId(id); }
    @Override public List<Transporte> listar() throws Exception { return dao.listar(); }
}
