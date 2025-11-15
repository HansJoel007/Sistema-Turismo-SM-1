package com.sistematurismo.modelo;

import com.sistematurismo.dao.DestinoTuristicoDAO;
import java.util.List;

public class ReporteDestinos extends Reporte {
    private final DestinoTuristicoDAO destinoDAO;

    public ReporteDestinos(DestinoTuristicoDAO destinoDAO) {
        super("Reporte de Destinos");
        this.destinoDAO = destinoDAO;
    }

    @Override
    public String generar() {
        try {
            List<DestinoTuristico> lista = destinoDAO.listar();
            return "Total destinos: " + lista.size();
        } catch (Exception e) {
            return "Error generando reporte: " + e.getMessage();
        }
    }
}
