package com.sistematurismo.servicio;

import com.sistematurismo.dao.RutaDAO;
import com.sistematurismo.modelo.Ruta;
import java.util.List;

public class RutaServiceImpl implements RutaService {
    private final RutaDAO dao;
    public RutaServiceImpl(RutaDAO dao){ this.dao = dao; }
    @Override public void guardar(Ruta r) throws Exception { dao.guardar(r); }
    @Override public void actualizar(Ruta r) throws Exception { dao.actualizar(r); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public Ruta buscar(int id) throws Exception { return dao.buscarPorId(id); }
    @Override public List<Ruta> listar() throws Exception { return dao.listar(); }
}
