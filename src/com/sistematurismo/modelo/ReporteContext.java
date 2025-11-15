package com.sistematurismo.modelo;

import com.sistematurismo.dao.*;

public class ReporteContext {
    public final UsuarioDAO usuarioDAO;
    public final DestinoTuristicoDAO destinoDAO;
    public final RutaDAO rutaDAO;
    public final EventoDAO eventoDAO;

    public ReporteContext(UsuarioDAO usuarioDAO,
                          DestinoTuristicoDAO destinoDAO,
                          RutaDAO rutaDAO,
                          EventoDAO eventoDAO) {
        this.usuarioDAO = usuarioDAO;
        this.destinoDAO = destinoDAO;
        this.rutaDAO = rutaDAO;
        this.eventoDAO = eventoDAO;
    }
}
