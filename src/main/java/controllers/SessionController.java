package controllers;

import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import repositorios.RepositorioUsuarios;
import dominio.Usuario;

public class SessionController implements WithSimplePersistenceUnit {

  public void show(Context context) {

    if (context.sessionAttribute("user_id") != null) {
      context.sessionAttribute("logeado", true);
      context.redirect("/");
    }

    Map<String, Object> modelo = new HashMap<>();
    String error = context.queryParam("error");

    if (error != null) {
      if (error.equals("unauthorized")) {
        modelo.put("error", "Necesitas iniciar sesión para acceder a esa página.");
      }
      if (error.equals("invalid")) {
        modelo.put("error", "Nombre de usuario o contraseña incorrectos.");
      }
      if (error.equals("desconocido")) {
        modelo.put("error", "Volve a intentarlo");
      }

    }
    context.render("/auth/login.hbs", modelo);
  }

  public void login(Context context) {
    try {

      var usuario = RepositorioUsuarios.getInstance().buscar(
          context.formParam("nombre"),
          context.formParam("password")
      );
      if (usuario == null) {
        context.redirect("/login?error=invalid");
        return;
      }

      context.sessionAttribute("user_id", usuario.getId());
      context.sessionAttribute("user_rol", usuario.getRol());

      Map<String, Object> modelo = new HashMap<>();

      modelo.put("nombre", "usuario.getNombre()");

      context.redirect("/");

    } catch (Exception e) {
      e.printStackTrace();
      context.status(500).redirect("/login?error=desconocido");
    }
  }


  public void showRegister(Context context) {
    if (context.sessionAttribute("user_id") != null) {
      context.sessionAttribute("logeado", true);
      context.redirect("/");
    }

    Map<String, Object> modelo = new HashMap<>();
    String error = context.queryParam("error");

    if (error != null) {
      if (error.equals("invalid")) {
        modelo.put("error", "Ese nombre de usuario ya está registrado.");
      }
      else if (error.equals("desconocido")) {
        modelo.put("error", "Ocurrió un error desconocido, por favor intente de nuevo.");
      }
    }
    context.render("/auth/register.hbs", modelo);
  }




  public void register(Context context) {
    try {

      RepositorioUsuarios rp = RepositorioUsuarios.getInstance();

      if (rp.buscarPorNombre(context.formParam("nombre")) != null) {
        context.redirect("/register?error=invalid");
        return;
      }

      Rol rol = Rol.ADMIN;

        withTransaction(() -> {
      var usuario = rp.registrar(
          context.formParam("nombre"),
          context.formParam("password"),
          rol,
          Integer.parseInt(Objects.requireNonNull(context.formParam("edad")))
          );

      });

      context.redirect("/login");

    } catch (Exception e) {
      Map<String, Object> modelo = new HashMap<>();
      e.printStackTrace();

      context.redirect("/register?error=desconocido");
    }
  }

  public void logout(Context ctx) {

     ctx.req().getSession().invalidate();

    ctx.redirect("/");
  }

}