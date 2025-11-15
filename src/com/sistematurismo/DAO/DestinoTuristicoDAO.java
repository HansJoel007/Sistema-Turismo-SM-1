// src/com/sistematurismo/dao/DestinoTuristicoDAO.java
package com.sistematurismo.dao;

import com.sistematurismo.modelo.DestinoTuristico;
import java.util.List;

public interface DestinoTuristicoDAO {
    void guardar(DestinoTuristico d) throws Exception;
    void actualizar(DestinoTuristico d) throws Exception;
    void eliminar(int id) throws Exception;
    DestinoTuristico buscarPorId(int id) throws Exception;
    List<DestinoTuristico> listar() throws Exception;
}
