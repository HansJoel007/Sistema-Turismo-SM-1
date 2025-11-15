package com.sistematurismo.servicio;

import com.sistematurismo.modelo.DestinoTuristico;
import java.util.List;

public interface DestinoTuristicoService {
    void guardar(DestinoTuristico d) throws Exception;
    void actualizar(DestinoTuristico d) throws Exception;
    void eliminar(int id) throws Exception;
    DestinoTuristico buscar(int id) throws Exception;
    List<DestinoTuristico> listar() throws Exception;
}
