package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Ruta;
import java.util.List;

public interface RutaService {
    void guardar(Ruta r) throws Exception;
    void actualizar(Ruta r) throws Exception;
    void eliminar(int id) throws Exception;
    Ruta buscar(int id) throws Exception;
    List<Ruta> listar() throws Exception;
}
