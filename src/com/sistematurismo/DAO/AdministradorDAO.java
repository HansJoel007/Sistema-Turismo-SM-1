// src/com/sistematurismo/dao/AdministradorDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Administrador;
import java.util.List;

public interface AdministradorDAO {
    void guardar(Administrador a) throws Exception;
    void actualizar(Administrador a) throws Exception;
    void eliminar(int id) throws Exception;
    Administrador buscarPorId(int id) throws Exception;
    Administrador buscarPorUsername(String username) throws Exception;
    List<Administrador> listar() throws Exception;
}
