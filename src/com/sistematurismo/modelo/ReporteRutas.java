package com.sistematurismo.modelo;

import com.sistematurismo.dao.RutaDAO;
import java.util.List;

public class ReporteRutas extends Reporte {
    private final RutaDAO rutaDAO;

    public ReporteRutas(RutaDAO rutaDAO) {
        super("Reporte de Rutas");
        this.rutaDAO = rutaDAO;
    }

    @Override
    public String generar() {
        try {
            List<Ruta> lista = rutaDAO.listar();
            return "Total rutas: " + lista.size();
        } catch (Exception e) {
            return "Error generando reporte: " + e.getMessage();
        }
    }
}
