package controllers;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Rol;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import repositorios.RepositorioSolicitudes;

public class SolicitudesEliminacionController implements WithSimplePersistenceUnit {


  public void mostrarSolicitudes(Context ctx){
    RepositorioSolicitudes rs = RepositorioSolicitudes.getInstance();
    Map<String, Object> model = new HashMap<>();

    withTransaction(() -> {

          List<SolicitudEliminacion> solicitudes = rs.getSolicitudesPendientes();
          List<String> sBloqueados               = rs.getTitulosBloqueados();


          Rol userRol = ctx.sessionAttribute("user_rol");

          model.put("esAdmin", userRol == Rol.ADMIN);
          model.put("estaLogueado", userRol != null);
          model.put("solicitudes", solicitudes);

          model.put("hechosBloqueados", sBloqueados);

        });
    ctx.render("admin/solicitudes_eliminacion.hbs", model);

  }


}
