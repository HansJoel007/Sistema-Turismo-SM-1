// src/com/sistematurismo/dao/RutaDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Ruta;
import java.util.List;

public interface RutaDAO {
    void guardar(Ruta r) throws Exception;
    void actualizar(Ruta r) throws Exception;
    void eliminar(int id) throws Exception;
    Ruta buscarPorId(int id) throws Exception;
    List<Ruta> listar() throws Exception;
}
