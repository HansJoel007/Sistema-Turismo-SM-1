// src/com/sistematurismo/dao/TuristaDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Turista;
import java.util.List;

public interface TuristaDAO {
    void guardar(Turista t) throws Exception;
    void actualizar(Turista t) throws Exception;
    void eliminar(int id) throws Exception;
    Turista buscarPorId(int id) throws Exception;
    Turista buscarPorUsername(String username) throws Exception;
    List<Turista> listar() throws Exception;
}
