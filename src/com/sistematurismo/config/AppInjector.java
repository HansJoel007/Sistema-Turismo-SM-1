// src/com/sistematurismo/config/AppInjector.java
package com.sistematurismo.config;

import com.sistematurismo.dao.*;
import com.sistematurismo.dao.archivo.*;

import com.sistematurismo.modelo.*;
import com.sistematurismo.servicio.*;
import com.sistematurismo.control.*;

public class AppInjector {

    // ====== DAOs (persistencia .data) ======
    public final UsuarioDAO usuarioDAO = new ArchivoUsuarioDAO();
    public final TuristaDAO turistaDAO = new ArchivoTuristaDAO(usuarioDAO);
    public final AdministradorDAO administradorDAO = new ArchivoAdministradorDAO(usuarioDAO);
    public final DestinoTuristicoDAO destinoDAO = new ArchivoDestinoTuristicoDAO();
    public final RutaDAO rutaDAO = new ArchivoRutaDAO();
    public final TransporteDAO transporteDAO = new ArchivoTransporteDAO();
    public final EventoDAO eventoDAO = new ArchivoEventoDAO();
    public final ItinerarioDAO itinerarioDAO = new ArchivoItinerarioDAO();
    public final RecomendacionDAO recomendacionDAO = new ArchivoRecomendacionDAO();
    public final ClimaDAO climaDAO = new ArchivoClimaDAO();

    // ====== Servicios ======
    public final AuthService authService = new AuthServiceImpl(usuarioDAO);
    public final TuristaService turistaService = new TuristaServiceImpl(turistaDAO);
    public final AdministradorService administradorService = new AdministradorServiceImpl(administradorDAO);
    public final DestinoTuristicoService destinoService = new DestinoTuristicoServiceImpl(destinoDAO);
    public final RutaService rutaService = new RutaServiceImpl(rutaDAO);
    public final TransporteService transporteService = new TransporteServiceImpl(transporteDAO);
    public final EventoService eventoService = new EventoServiceImpl(eventoDAO);
    public final ItinerarioService itinerarioService = new ItinerarioServiceImpl(itinerarioDAO);
    public final RecomendacionService recomendacionService = new RecomendacionServiceImpl(recomendacionDAO);
    public final ClimaService climaService = new ClimaServiceImpl(climaDAO);

    // ====== Reportes (Factory con OCP) ======
    public final ReporteContext reporteContext =
            new ReporteContext(usuarioDAO, destinoDAO, rutaDAO, eventoDAO);
    public final ReporteFactory reporteFactory = new ReporteFactory(reporteContext);
    public final ReporteService reporteService;

    // ====== Controladores ======
    public final LoginController loginController;
    public final TuristaController turistaController;
    public final AdministradorController administradorController;
    public final DestinoController destinoController;
    public final RutaController rutaController;
    public final TransporteController transporteController;
    public final EventoController eventoController;
    public final ItinerarioController itinerarioController;
    public final RecomendacionController recomendacionController;
    public final ClimaController climaController;
    public final ReporteController reporteController;

    public AppInjector() {
        // Registrar tipos de reporte
        reporteFactory.register("usuarios", ctx -> new ReporteUsuarios(ctx.usuarioDAO));
        reporteFactory.register("destinos", ctx -> new ReporteDestinos(ctx.destinoDAO));
        reporteFactory.register("rutas",    ctx -> new ReporteRutas(ctx.rutaDAO));
        reporteFactory.register("eventos",  ctx -> new ReporteEventos(ctx.eventoDAO));
        reporteService = new ReporteServiceImpl(reporteFactory);

        // Instanciar controladores con sus servicios
        loginController = new LoginController(authService);
        turistaController = new TuristaController(turistaService);
        administradorController = new AdministradorController(administradorService);
        destinoController = new DestinoController(destinoService);
        rutaController = new RutaController(rutaService);
        transporteController = new TransporteController(transporteService);
        eventoController = new EventoController(eventoService);
        itinerarioController = new ItinerarioController(itinerarioService);
        recomendacionController = new RecomendacionController(recomendacionService);
        climaController = new ClimaController(climaService);
        reporteController = new ReporteController(reporteService);
    }
}
