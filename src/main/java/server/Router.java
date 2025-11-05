package server;

import static dominio.Rol.ADMIN;
import static dominio.Rol.USER;

import controllers.ColeccionesController;
import controllers.HechosController;
import controllers.SessionController;
import controllers.SolicitudesEliminacionController;
import io.javalin.Javalin;
import controllers.HomeController;

public class Router {
  // TODO GENERAL
  //  -> Que vamos a poner en la pagina Home
  //  -> Users recorrer colecciones
  //  -> Mejorar pagina de login y register
  //  -> Fuente metamapta y demo

  //TODO - USER
  // -> Mis hechos (historial de creacion de hechos dinamicos)
  // -> Mis solicitudes (historial de solicitudes de eliminacion)
  // -> Perfil

  //TODO - ADMIN
  // -> Estadisitcias
  // -> solicitudes_hechos (VER, ACEPTAR, ACEPTAR CON CAMBIOS, ELIMINAR)
  // -> Fuentes( CREAR, ELIMINAR)
  // -> Colecciones (EDITAR, ELIMINAR)
  // -> Eliminar y cancelar eliminacion de hechos(Probar si andan hechos bloqueados)
  // -> Puede cambiar el consenso de una coleccion

  public void configure(Javalin app) {



    HomeController controller = new HomeController();
    HechosController hController = new HechosController();
    SessionController sController = new SessionController();
    ColeccionesController coleccionesController = new ColeccionesController();
    SolicitudesEliminacionController solicitudesEliminacionController = new SolicitudesEliminacionController();

    app.get("/home", ctx -> ctx.render("home.hbs", controller.index(ctx)));
    app.get("/", ctx -> ctx.redirect("/home"));

    app.get("/hecho/{id}", ctx ->ctx.render("hecho.hbs", hController.mostrarHecho(ctx)));

    app.get("/login", sController::show);
    app.post("/login", sController::login);

    app.get("/logout", sController::logout);

    app.get("/register", sController::showRegister);
    app.post("/register", sController::register);

    app.get("/solicitud_eliminacion",ctx ->ctx.render("solicitud_eliminacion.hbs",
        hController.showSolicitudEliminacion(ctx)));

    app.post("/solicitud_eliminacion", solicitudesEliminacionController::crearSolicitudEliminacion);

    app.get("/hecho_nuevo", ctx -> ctx.render("hecho_nuevo.hbs",
        hController.FormHechoDinamica(ctx)), USER);

    app.post("/hecho_nuevo",  ctx -> {
      hController.crearHechoDinamico(ctx);
      ctx.status(201);
    }
    );

    app.get("/user/mis_hechos", hController::mostrarHistorialUsuario, USER);

    app.get("/admin/colecciones",
        ctx ->ctx.render("admin/colecciones.hbs",
            coleccionesController.mostrarColecciones(ctx)),
            ADMIN);
    app.get("/admin/colecciones/crear",
        ctx -> ctx.render("admin/nueva-coleccion.hbs",
            coleccionesController.mostrarFormularioCrear(ctx))
           , ADMIN);

    app.post("/admin/colecciones/crear",
        ctx -> { coleccionesController.crear(ctx);
      ctx.status(201);
    }, ADMIN);

    app.get("/admin/colecciones/{id}/hechos",
        ctx -> ctx.render("admin/detalle-coleccion.hbs",
        coleccionesController.mostrarHechosColeccion(ctx)),
        ADMIN);

    app.get("/admin/solicitudes_eliminacion",
        ctx -> ctx.render("admin/solicitudes_eliminacion.hbs",
        solicitudesEliminacionController.mostrarSolicitudes(ctx))
        , ADMIN);

      app.post("/admin/hechos/:id/aceptar",
              ctx -> solicitudesEliminacionController.aceptarHecho(ctx),
              ADMIN
      );

      app.post("/admin/hechos/:id/rechazar",
              ctx -> solicitudesEliminacionController.rechazarHecho(ctx),
              ADMIN
      );

      app.post("/admin/hechos/:id/modificar",
              ctx -> solicitudesEliminacionController.solicitarModificacion(ctx),
              ADMIN
      );

      app.get("/admin/solicitudes_hechos", hController::mostrarHechosPendientes, ADMIN);

  }
}
