package com.sistematurismo.servicio;

import com.sistematurismo.dao.DestinoTuristicoDAO;
import com.sistematurismo.modelo.DestinoTuristico;
import java.util.List;

public class DestinoTuristicoServiceImpl implements DestinoTuristicoService {

    private final DestinoTuristicoDAO dao;

    public DestinoTuristicoServiceImpl(DestinoTuristicoDAO dao){ this.dao = dao; }

    @Override public void guardar(DestinoTuristico d) throws Exception { dao.guardar(d); }
    @Override public void actualizar(DestinoTuristico d) throws Exception { dao.actualizar(d); }
    @Override public void eliminar(int id) throws Exception { dao.eliminar(id); }
    @Override public DestinoTuristico buscar(int id) throws Exception { return dao.buscarPorId(id); }
    @Override public List<DestinoTuristico> listar() throws Exception { return dao.listar(); }
}
