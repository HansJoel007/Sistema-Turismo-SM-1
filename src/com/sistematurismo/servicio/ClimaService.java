package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Clima;
import java.util.List;

public interface ClimaService {
    void guardar(Clima c) throws Exception;
    List<Clima> listarPorDestino(int destinoId) throws Exception;
}
