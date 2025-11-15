// src/com/sistematurismo/dao/EventoDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Evento;
import java.util.List;

public interface EventoDAO {
    void guardar(Evento e) throws Exception;
    void actualizar(Evento e) throws Exception;
    void eliminar(int id) throws Exception;
    Evento buscarPorId(int id) throws Exception;
    List<Evento> listar() throws Exception;
}
