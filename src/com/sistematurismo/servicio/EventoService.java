package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Evento;
import java.util.List;

public interface EventoService {
    void guardar(Evento e) throws Exception;
    void actualizar(Evento e) throws Exception;
    void eliminar(int id) throws Exception;
    Evento buscar(int id) throws Exception;
    List<Evento> listar() throws Exception;
}
