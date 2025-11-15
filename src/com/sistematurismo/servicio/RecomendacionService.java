package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Recomendacion;
import java.util.List;

public interface RecomendacionService {
    void guardar(Recomendacion r) throws Exception;
    void eliminar(int id) throws Exception;
    List<Recomendacion> listarPorTurista(int turistaId) throws Exception;
}
