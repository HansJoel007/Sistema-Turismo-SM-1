// src/com/sistematurismo/dao/archivo/ArchivoTuristaDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.TuristaDAO;
import com.sistematurismo.dao.UsuarioDAO;
import com.sistematurismo.modelo.Turista;
import com.sistematurismo.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class ArchivoTuristaDAO implements TuristaDAO {

    private final UsuarioDAO usuarioDAO;

    public ArchivoTuristaDAO(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public void guardar(Turista t) throws Exception {
        usuarioDAO.guardar(t);
    }

    @Override
    public void actualizar(Turista t) throws Exception {
        usuarioDAO.actualizar(t);
    }

    @Override
    public void eliminar(int id) throws Exception {
        usuarioDAO.eliminar(id);
    }

    @Override
    public Turista buscarPorId(int id) throws Exception {
        Usuario u = usuarioDAO.buscarPorId(id);
        return (u instanceof Turista) ? (Turista) u : null;
    }

    @Override
    public Turista buscarPorUsername(String username) throws Exception {
        Usuario u = usuarioDAO.buscarPorUsername(username);
        return (u instanceof Turista) ? (Turista) u : null;
    }

    @Override
    public List<Turista> listar() throws Exception {
        List<Usuario> todos = usuarioDAO.listarTodos();
        List<Turista> out = new ArrayList<>();
        for (Usuario u : todos) {
            if (u instanceof Turista) {
                out.add((Turista) u);
            }
        }
        return out;
    }
}
