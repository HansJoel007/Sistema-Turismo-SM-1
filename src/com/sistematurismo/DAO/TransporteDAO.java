// src/com/sistematurismo/dao/TransporteDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Transporte;
import java.util.List;

public interface TransporteDAO {
    void guardar(Transporte t) throws Exception;
    void actualizar(Transporte t) throws Exception;
    void eliminar(int id) throws Exception;
    Transporte buscarPorId(int id) throws Exception;
    List<Transporte> listar() throws Exception;
}
