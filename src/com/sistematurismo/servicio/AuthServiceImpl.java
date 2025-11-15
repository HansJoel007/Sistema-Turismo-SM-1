package com.sistematurismo.servicio;

import com.sistematurismo.dao.UsuarioDAO;
import com.sistematurismo.modelo.Usuario;

public class AuthServiceImpl implements AuthService {

    private final UsuarioDAO usuarioDAO;

    public AuthServiceImpl(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public Usuario login(String username, String password) throws Exception {
        Usuario u = usuarioDAO.buscarPorUsername(username);
        if (u == null || u.getPassword() == null) return null;
        return u.getPassword().equals(password) ? u : null;
    }

    @Override
    public void registrar(Usuario usuario) throws Exception {
        usuarioDAO.guardar(usuario);
    }
}
