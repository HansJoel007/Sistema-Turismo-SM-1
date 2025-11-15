// src/com/sistematurismo/dao/ClimaDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.Clima;
import java.util.List;

public interface ClimaDAO {
    void guardar(Clima c) throws Exception;
    List<Clima> listarPorDestino(int destinoId) throws Exception;
}
