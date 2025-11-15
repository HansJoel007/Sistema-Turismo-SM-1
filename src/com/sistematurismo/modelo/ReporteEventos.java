package com.sistematurismo.modelo;

import com.sistematurismo.dao.EventoDAO;
import java.util.List;

public class ReporteEventos extends Reporte {
    private final EventoDAO eventoDAO;

    public ReporteEventos(EventoDAO eventoDAO) {
        super("Reporte de Eventos");
        this.eventoDAO = eventoDAO;
    }

    @Override
    public String generar() {
        try {
            List<Evento> lista = eventoDAO.listar();
            return "Total eventos: " + lista.size();
        } catch (Exception e) {
            return "Error generando reporte: " + e.getMessage();
        }
    }
}
