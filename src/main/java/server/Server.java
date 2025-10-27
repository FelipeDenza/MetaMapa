package server;

import dominio.Rol;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.ForbiddenResponse;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.security.RouteRole;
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

      // Obtenemos los roles permitidos para ESTA ruta
      // Esto viene de tu Router, ej: Set.of(Rol.ADMIN)
      Set<RouteRole> permittedRoles = ctx.routeRoles();

      // 1. Si la ruta no tiene roles (es pública), todos pasan.
      if (permittedRoles.isEmpty()) {
        return; // Continuar con el handler de la ruta
      }

      // Obtenemos el rol del usuario desde la sesión
      Rol userRol = ctx.sessionAttribute("user_rol");

      if (userRol == null) {
        // 2. Si la ruta SÍ requiere roles pero el usuario no está logueado
        // Lanzamos una excepción para detener la solicitud
        throw new UnauthorizedResponse("No autorizado. Necesitas iniciar sesión.");
      }

      if (permittedRoles.contains(userRol)) {
        // 3. Si el usuario tiene un rol permitido (ej: ADMIN), pasa.
        return; // Continuar con el handler de la ruta
      } else {

        throw new ForbiddenResponse("Acceso denegado. No tienes permisos.");
      }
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