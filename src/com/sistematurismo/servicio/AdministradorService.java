package com.sistematurismo.servicio;

import com.sistematurismo.modelo.Administrador;
import java.util.List;

public interface AdministradorService {
    void registrar(Administrador a) throws Exception;
    List<Administrador> listar() throws Exception;
}
