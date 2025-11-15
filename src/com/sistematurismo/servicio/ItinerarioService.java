package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Itinerario;
import java.util.List;

public interface ItinerarioService {
    void guardar(Itinerario i) throws Exception;
    void actualizar(Itinerario i) throws Exception;
    void eliminar(int id) throws Exception;
    Itinerario buscar(int id) throws Exception;
    List<Itinerario> listar() throws Exception;
    Itinerario clonar(Itinerario original) throws Exception;
}
