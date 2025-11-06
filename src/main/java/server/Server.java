package server;

import dominio.Rol;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.ForbiddenResponse;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.security.RouteRole;
import java.util.Map;
import java.util.Set;
import server.templates.JavalinHandlebars;
import server.templates.JavalinRenderer;

public class Server {
  public void start() {

    var app = Javalin.create(config -> {
      initializeStaticFiles(config);
      initializeTemplating(config);

    });

    app.beforeMatched(ctx -> {

      Set<RouteRole> permittedRoles = ctx.routeRoles();

      if (permittedRoles.isEmpty()) {
        return;
      }

      Rol userRol = ctx.sessionAttribute("user_rol");

      if (userRol == null) {

        throw new UnauthorizedResponse("No autorizado. Necesitas iniciar sesión.");
      }

      if (permittedRoles.contains(userRol)
          || (userRol == Rol.ADMIN && permittedRoles.contains(Rol.USER))) {
        // PASA
        return;
      } else {

        throw new ForbiddenResponse("Acceso denegado. No tienes permisos.");
      }
    });

    app.before("/login", ctx -> {

      Rol userRol = ctx.sessionAttribute("user_rol");

      if (userRol != null) {
        ctx.redirect("/home");
      }

    });


    // Manejador para 401 - No Autorizado (No logueado)
    app.exception(UnauthorizedResponse.class, (e, ctx) -> {

      ctx.status(401).redirect("/login?error=unauthorized");
    });

    // Manejador para 403 - Prohibido (No tiene permisos)
    app.exception(ForbiddenResponse.class, (e, ctx) -> {

      ctx.status(403).render("auth/login.hbs",
          Map.of(
              "error", e.getMessage())
      );
    });

    // Manejador para 404 - No Encontrado
    app.exception(NotFoundResponse.class, (e, ctx) -> {
      ctx.status(404).render("auth/login.hbs");
    });

    // Manejador para 500 - Errores Internos del Servidor
    app.exception(Exception.class, (e, ctx) -> {

      ctx.status(500).render("exception/server-error.html",
          Map.of("error", "Ocurrió un error inesperado en el servidor.")
      );
    });

    new Router().configure(app);
    app.start(9001);

    
  }

  private void initializeTemplating(JavalinConfig config) {
    config.fileRenderer(
        new JavalinRenderer().register("hbs", new JavalinHandlebars())
    );
  }

  private static void initializeStaticFiles(JavalinConfig config) {
    config.staticFiles.add(staticFileConfig -> {
      staticFileConfig.hostedPath = "/assets";
      staticFileConfig.directory = "/assets";
    });
  }
}