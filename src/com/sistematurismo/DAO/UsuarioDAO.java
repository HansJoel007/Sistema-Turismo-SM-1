// src/com/sistematurismo/dao/UsuarioDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Usuario;
import java.util.List;

public interface UsuarioDAO {
    void guardar(Usuario u) throws Exception;
    void actualizar(Usuario u) throws Exception;
    void eliminar(int id) throws Exception;
    Usuario buscarPorId(int id) throws Exception;
    Usuario buscarPorUsername(String username) throws Exception;
    List<Usuario> listarTodos() throws Exception;
}
