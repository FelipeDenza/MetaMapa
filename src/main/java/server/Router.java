package server;

import controllers.HechosController;
import controllers.SessionController;
import io.javalin.Javalin;
import controllers.HomeController;

public class Router {
  public void configure(Javalin app) {
    HomeController controller = new HomeController();
    HechosController hController = new HechosController();
    SessionController sController = new SessionController();

    /*app.before(ctx -> {
      entityManager().clear();
    });*/

    app.get("/home", ctx -> ctx.render("home.hbs", controller.index(ctx)));
    app.get("/", ctx -> ctx.redirect("/home"));

    app.get("/hecho/{id}", ctx ->ctx.render("hecho.hbs", hController.mostrarHecho(ctx)));

    app.get("/login", sController::show);
    app.post("/login", sController::create);

    app.get("/register", sController::showRegister);
    app.post("/register", sController::createUser);

    app.get("/solicitud_eliminacion", hController :: showSolicitudEliminacion);
    app.post("/solicitud_eliminacion", hController ::crearSolicitudEliminacion);

    app.get("/hecho_nuevo", ctx -> ctx.render("hecho_nuevo.hbs"));
    app.post("/hecho_nuevo", hController :: crearHechoDinamico);

  }
}
