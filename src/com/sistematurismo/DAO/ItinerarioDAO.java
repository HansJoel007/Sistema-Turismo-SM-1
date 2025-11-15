// src/com/sistematurismo/dao/ItinerarioDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Itinerario;
import java.util.List;

public interface ItinerarioDAO {
    void guardar(Itinerario i) throws Exception;
    void actualizar(Itinerario i) throws Exception;
    void eliminar(int id) throws Exception;
    Itinerario buscarPorId(int id) throws Exception;
    List<Itinerario> listar() throws Exception;
}
