package controllers;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Rol;
import dominio.Solicitud.SolicitudEliminacion;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioFuente;
import repositorios.RepositorioSolicitudes;

public class SolicitudesEliminacionController {


  public void mostrarSolicitudes(Context ctx){
    RepositorioSolicitudes rs = RepositorioSolicitudes.getInstance();

      List<SolicitudEliminacion>  solicitudes = rs.getSolicitudesPendientes();
      List<String> sBloqueados = rs.getTitulosBloqueados();



    Map<String, Object> model = new HashMap<>();


    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("solicitudes", solicitudes);

    model.put("hechosBloqueados", sBloqueados);


    ctx.render("admin/solicitudes_eliminacion.hbs", model);

  }


}
