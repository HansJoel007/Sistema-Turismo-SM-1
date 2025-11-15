// src/com/sistematurismo/dao/RecomendacionDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Recomendacion;
import java.util.List;

public interface RecomendacionDAO {
    void guardar(Recomendacion r) throws Exception;
    void eliminar(int id) throws Exception;
    List<Recomendacion> listarPorTurista(int turistaId) throws Exception;
}
