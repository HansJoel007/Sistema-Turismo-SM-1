package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Usuario;

public interface AuthService {
    Usuario login(String username, String password) throws Exception;
    void registrar(Usuario usuario) throws Exception;
}
