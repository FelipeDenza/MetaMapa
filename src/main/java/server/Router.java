package server;

import io.javalin.Javalin;
import controllers.HomeController;

public class Router {
  public void configure(Javalin app) {
    HomeController controller = new HomeController();

    /*app.before(ctx -> {
      entityManager().clear();
    });*/

    app.get("/home", ctx -> ctx.render("home.hbs", controller.index(ctx)));
    app.get("/", ctx -> ctx.redirect("/home"));

    app.get("/hecho/{id}", ctx ->ctx.render("hecho.hbs", controller.mostrarHecho(ctx))
    );

  }
}
