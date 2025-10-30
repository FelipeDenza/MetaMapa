package controllers;

import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;

import java.util.HashMap;
import java.util.Map;
import repositorios.RepositorioUsuarios;
import dominio.Usuario;

public class SessionController implements WithSimplePersistenceUnit {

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


  public void login(Context context) {
    try {
      withTransaction(() -> {
      var usuario = RepositorioUsuarios.getInstance().buscar(
          context.formParam("nombre"),
          context.formParam("password")
      );

      context.sessionAttribute("user_id", usuario.getId());
      context.sessionAttribute("user_rol", usuario.getRol());

      Map<String, Object> modelo = new HashMap<>();

      modelo.put("nombre", "usuario.getNombre()");
      });
      context.redirect("/");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();
      context.redirect("/login?error=true");
    }
  }

  public void register(Context context) {
    try {
      withTransaction(() -> {
      RepositorioUsuarios rp = RepositorioUsuarios.getInstance();

      if (rp.buscarPorNombre(context.formParam("nombre")).isPresent()) {
        //La idea es validar si el nombre de usuario existe
        context.redirect("/register?error=true");
        return;
      }

      Rol rol = Rol.ADMIN;

      var usuario = rp.registrar(
          context.formParam("nombre"),
          context.formParam("password"),
          rol
      );

      });
      context.redirect("/login");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();

      context.redirect("/register?error=true");
    }
  }

  public void logout(Context ctx) {

     ctx.req().getSession().invalidate();

    ctx.redirect("/");
  }

}