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
    context.render("/auth/login.hbs", modelo);
  }

  public void showRegister(Context context) {
    if (context.sessionAttribute("user_id") != null) {
      context.sessionAttribute("logeado", true);
      context.redirect("/");
    }

    Map<String, Object> modelo = new HashMap<>();
    if ("true".equals(context.queryParam("error"))) {
      modelo.put("error", "usuario ya registrado");
    }
    context.render("/auth/register.hbs", modelo);
  }


  public void create(Context context) {
    try {
      var usuario = RepositorioUsuarios.INSTANCE.buscar(
          context.formParam("nombre"),
          context.formParam("password")
      );

      context.sessionAttribute("user_id", usuario.getId());
      Map<String, Object> modelo = new HashMap<>();

      modelo.put("nombre", "usuario.getNombre()");

      context.redirect("/");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();
      context.redirect("/login?error=true");
    }
  }

  public void createUser(Context context) {
    try {

      RepositorioUsuarios rp = RepositorioUsuarios.INSTANCE;

      if (rp.buscarPorNombre(context.formParam("nombre")).isPresent()) {
        //La idea es validar si el nombre de usuario existe
        context.redirect("/register?error=true");
        return;
      }

      var usuario = rp.registrar(
          context.formParam("nombre"),
          context.formParam("password")
      );

      context.redirect("/login");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();

      context.redirect("/register?error=true");
    }
  }

}