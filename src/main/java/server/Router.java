package server;

import static dominio.Rol.ADMIN;

import controllers.ColeccionesController;
import controllers.HechosController;
import controllers.SessionController;
import controllers.SolicitudesEliminacionController;
import io.javalin.Javalin;
import controllers.HomeController;

public class Router {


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

    app.post("/register", ctx -> {
      sController.register(ctx);
      ctx.status(201);
    });

    app.get("/solicitud_eliminacion", hController :: showSolicitudEliminacion);

    app.post("/solicitud_eliminacion",ctx -> {
      hController.crearSolicitudEliminacion(ctx);
      ctx.status(201);
    });

    app.get("/hecho_nuevo", ctx -> ctx.render("hecho_nuevo.hbs", hController.FormHechoDinamica(ctx)));

    app.post("/hecho_nuevo",  ctx -> {
      hController.crearHechoDinamico(ctx);
      ctx.status(201);
    }
    );


    //ADMIN
    app.get("/admin/colecciones",
        ctx ->ctx.render("admin/colecciones.hbs", coleccionesController.mostrarColecciones(ctx)),
        ADMIN);
    app.get("/admin/colecciones/crear", ctx -> ctx.render("admin/nueva-coleccion.hbs", coleccionesController.mostrarFormularioCrear(ctx)), ADMIN);

    app.post("/admin/colecciones/crear", ctx -> {
      coleccionesController.crear(ctx);
      ctx.status(201);
    }, ADMIN);

    app.get("/admin/colecciones/{id}/hechos",  coleccionesController::mostrarHechosColeccion, ADMIN);

    app.get("/admin/solicitudes_eliminacion",  solicitudesEliminacionController::mostrarSolicitudes, ADMIN);


  }
}
