package controllers;

import io.javalin.http.Context;

import java.util.HashMap;
import java.util.Map;
import repositorios.RepositorioUsuarios;
import dominio.Usuario;

public class SessionController {

  public void show(Context context) {
    if (context.sessionAttribute("user_id") != null) {
      context.sessionAttribute("logeado", true);
      context.redirect("/");
    }

    Map<String, Object> modelo = new HashMap<>();
    if ("true".equals(context.queryParam("error"))) {
      modelo.put("error", "usuario o contraseña invalidas");
    }
    context.render("login.hbs", modelo);
  }


  public void create(Context context) {
    try {
      var usuario = RepositorioUsuarios.INSTANCE.buscar(
          context.formParam("nombre"),
          context.formParam("password")
      );

      context.sessionAttribute("user_id", usuario.getId());
      context.redirect("/");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();

      context.redirect("/login?error=true");
    }
  }
}
