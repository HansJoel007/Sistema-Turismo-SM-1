package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Transporte;
import java.util.List;

public interface TransporteService {
    void guardar(Transporte t) throws Exception;
    void actualizar(Transporte t) throws Exception;
    void eliminar(int id) throws Exception;
    Transporte buscar(int id) throws Exception;
    List<Transporte> listar() throws Exception;
}
