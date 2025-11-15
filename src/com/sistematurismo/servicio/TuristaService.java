package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Turista;
import java.util.List;

public interface TuristaService {
    void registrar(Turista t) throws Exception;
    List<Turista> listar() throws Exception;
}
