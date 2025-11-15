// src/com/sistematurismo/dao/archivo/ArchivoAdministradorDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.AdministradorDAO;
import com.sistematurismo.dao.UsuarioDAO;
import com.sistematurismo.modelo.Administrador;
import com.sistematurismo.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class ArchivoAdministradorDAO implements AdministradorDAO {

    private final UsuarioDAO usuarioDAO;

    public ArchivoAdministradorDAO(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public void guardar(Administrador a) throws Exception {
        usuarioDAO.guardar(a);
    }

    @Override
    public void actualizar(Administrador a) throws Exception {
        usuarioDAO.actualizar(a);
    }

    @Override
    public void eliminar(int id) throws Exception {
        usuarioDAO.eliminar(id);
    }

    @Override
    public Administrador buscarPorId(int id) throws Exception {
        Usuario u = usuarioDAO.buscarPorId(id);
        return (u instanceof Administrador) ? (Administrador) u : null;
    }

    @Override
    public Administrador buscarPorUsername(String username) throws Exception {
        Usuario u = usuarioDAO.buscarPorUsername(username);
        return (u instanceof Administrador) ? (Administrador) u : null;
    }

    @Override
    public List<Administrador> listar() throws Exception {
        List<Usuario> todos = usuarioDAO.listarTodos();
        List<Administrador> out = new ArrayList<>();
        for (Usuario u : todos) {
            if (u instanceof Administrador) {
                out.add((Administrador) u);
            }
        }
        return out;
    }
}
