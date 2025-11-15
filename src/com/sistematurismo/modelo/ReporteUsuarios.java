package com.sistematurismo.modelo;

import com.sistematurismo.dao.UsuarioDAO;
import java.util.List;

public class ReporteUsuarios extends Reporte {
    private final UsuarioDAO usuarioDAO;

    public ReporteUsuarios(UsuarioDAO usuarioDAO) {
        super("Reporte de Usuarios");
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public String generar() {
        try {
            List<Usuario> lista = usuarioDAO.listarTodos();
            int admins=0, turistas=0;
            for (Usuario u : lista) {
                if ("ADMIN".equalsIgnoreCase(u.getRol())) admins++; else turistas++;
            }
            return "Total usuarios: " + lista.size() +
                   "\n- Turistas: " + turistas +
                   "\n- Administradores: " + admins;
        } catch (Exception e) {
            return "Error generando reporte: " + e.getMessage();
        }
    }
}
