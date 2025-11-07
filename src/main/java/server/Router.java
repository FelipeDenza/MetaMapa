package server;

import static dominio.Rol.ADMIN;
import static dominio.Rol.USER;

import controllers.ColeccionesController;
import controllers.EstadisticasController;
import controllers.FuenteController;
import controllers.HechosController;
import controllers.PanelController;
import controllers.SessionController;
import controllers.SolicitudesEliminacionController;
import io.javalin.Javalin;
import controllers.HomeController;

public class Router {

  // TODO -> ELIMINAR TODOS LOS COMENTARIOS Y SYSTEM.OUT.PRINTL


  // TODO GENERAL
  //  -> Que vamos a poner en la pagina Home
  //  -> Users recorrer colecciones
  //  -> Fuente metamapta y demo

  //TODO - USER
  // -> Mis solicitudes (historial de solicitudes de eliminacion)
  // -> Perfil

  //TODO - ADMIN
  // -> Estadisitcias
  // -> Fuentes( funcion ELIMINAR), (preguntar como se pueden probar la dema y la metamapa)
  // -> Colecciones (EDITAR, ELIMINAR)
  // -> Eliminar y cancelar eliminacion de hechos
  // -> Puede cambiar el consenso de una coleccion
  // -> Detector de spam,

  public void configure(Javalin app) {


    HomeController controller = new HomeController();
    HechosController hController = new HechosController();
    SessionController sController = new SessionController();
    ColeccionesController coleccionesController = new ColeccionesController();
    SolicitudesEliminacionController solicitudesEliminacionController = new SolicitudesEliminacionController();
    FuenteController fuenteC = new FuenteController();
    PanelController panelController = new PanelController();
    EstadisticasController estadisticasController = new EstadisticasController();

    app.get("/home", ctx -> ctx.render("home.hbs", controller.index(ctx)));
    app.get("/", ctx -> ctx.redirect("/home"));

    app.get("/hecho/{id}", ctx -> ctx.render("hecho.hbs", hController.mostrarHecho(ctx)));

    app.get("/login", sController::show);
    app.post("/login", sController::login);

    app.get("/logout", sController::logout);

    app.get("/register", sController::showRegister);
    app.post("/register", sController::register);

    app.get("/solicitud_eliminacion", ctx -> ctx.render("solicitud_eliminacion.hbs",
        hController.showSolicitudEliminacion(ctx)));

    app.post("/solicitud_eliminacion", solicitudesEliminacionController::crearSolicitudEliminacion);

    app.get("/hecho_nuevo", ctx -> ctx.render("hecho_nuevo.hbs",
        hController.FormHechoDinamica(ctx)), USER, ADMIN);

    app.post("/hecho_nuevo",
        hController::crearHechoDinamico
    );

    app.get("/user/mis_hechos", hController::mostrarHistorialUsuario, USER);

    app.get("/admin/colecciones",
        ctx -> ctx.render("admin/colecciones.hbs",
            coleccionesController.mostrarColecciones(ctx)),
        ADMIN);
    app.get("/admin/colecciones/crear",
        ctx -> ctx.render("admin/nueva-coleccion.hbs",
            coleccionesController.mostrarFormularioCrear(ctx))
        , ADMIN);

    app.post("/admin/colecciones/crear",
        coleccionesController::crear, ADMIN);

    app.get("/admin/colecciones/{id}/hechos",
        ctx -> ctx.render("admin/detalle-coleccion.hbs",
            coleccionesController.mostrarHechosColeccion(ctx)),
        ADMIN);

    app.get("/admin/solicitudes_eliminacion",
        ctx -> ctx.render("admin/solicitudes_eliminacion.hbs",
            solicitudesEliminacionController.mostrarSolicitudes(ctx))
        , ADMIN);

    app.post("/admin/hechos/{id}/aceptar",
        hController::aceptarHecho,
        ADMIN
    );

    app.post("/admin/hechos/{id}/rechazar",
        hController::rechazarHecho,
        ADMIN
    );

    app.post("/admin/hechos/{id}/modificar",
        hController::aceptarConModificaciones,
        ADMIN
    );

    app.get("/admin/solicitudes_hechos", hController::mostrarHechosPendientes, ADMIN);

    app.get("/admin/crearFuente", fuenteC::formFuentes, ADMIN);

    app.get("/admin/fuentes/campos-dinamicos",
        fuenteC::mostrarCamposDinamicos);

    app.post("/admin/fuentes/crear",
        fuenteC::crear, ADMIN);

    app.post("/solicitudes/aceptar",
        solicitudesEliminacionController::aceptarSolicitud,
        ADMIN
    );

    app.post("/solicitudes/rechazar",
        solicitudesEliminacionController::rechazarSolicitud,
        ADMIN
    );

    app.get("/admin/panel-control",
      panelController :: mostrarPanel,
        ADMIN
    );

    app.get("/coleccion/{id}",
        panelController::mostrarColeccion,
        ADMIN
    );

    app.post("/coleccion/{id}/modificar-fuente",
        panelController::modificarFuente,
        ADMIN
    );

    app.post("/coleccion/{id}/modificar-consenso",
        panelController::modificarConsenso,
        ADMIN
    );



    app.get("/admin/estadisticas", ctx -> {
      try {
        ctx.render("admin/estadisticas.hbs", estadisticasController.mostrarEstadisticas(ctx));
      } catch (Exception e) {
        e.printStackTrace();
        ctx.result("Error al renderizar la vista: " + e.getMessage());
      }
    }, ADMIN);
  }
}
