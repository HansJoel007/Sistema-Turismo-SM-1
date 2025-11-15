package com.sistematurismo.modelo;

import java.util.HashMap;
import java.util.Map;
import com.sistematurismo.modelo.interfaces.IReporteFactory;

public class ReporteFactory implements IReporteFactory {

    private final ReporteContext context;
    private final Map<String, ReportSupplier> registry = new HashMap<>();

    public ReporteFactory(ReporteContext context) {
        this.context = context;
    }

    // OCP: Registrar nuevos reportes sin modificar esta clase
    public void register(String tipo, ReportSupplier supplier) {
        if (tipo != null && supplier != null) {
            registry.put(tipo.toLowerCase(), supplier);
        }
    }

    @Override
    public Reporte crearReporte(String tipo) {
        if (tipo == null) return null;
        ReportSupplier sup = registry.get(tipo.toLowerCase());
        return (sup == null) ? null : sup.create(context);
    }
}
