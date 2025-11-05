package controllers;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.HechoDinamico;
import dominio.Rol;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import repositorios.RepositorioHechosDinamicos;
import repositorios.RepositorioSolicitudes;

public class SolicitudesEliminacionController implements WithSimplePersistenceUnit {


  public  Map<String, Object> mostrarSolicitudes(Context ctx){
    RepositorioSolicitudes rs = RepositorioSolicitudes.getInstance();
    Map<String, Object> model = new HashMap<>();



          List<SolicitudEliminacion> solicitudes = rs.getSolicitudesPendientes();
          List<String> sBloqueados               = rs.getTitulosBloqueados();


          Rol userRol = ctx.sessionAttribute("user_rol");

          model.put("esAdmin", userRol == Rol.ADMIN);
          model.put("estaLogueado", userRol != null);
          model.put("solicitudes", solicitudes);

          model.put("hechosBloqueados", sBloqueados);


    return model;

  }

  public void crearSolicitudEliminacion(Context ctx) {
    try{
      withTransaction(() -> {
        RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();

        String titulo = ctx.formParam("tituloDelHecho");
        String motivo = ctx.formParam("motivo");

        //TODO - Como era lo del detector
        //DetectorDeSpam ds = new DetectorDeSpam(null);
        SolicitudEliminacion solicitud = new SolicitudEliminacion(
                titulo,
            motivo,
            null
        );


        repoSolicitudes.agregar(solicitud);
      });

      ctx.redirect("/");
    }catch(Exception e){
      e.printStackTrace();
      ctx.status(500);
    }

  }


  public void aceptarHecho(Context ctx) {}

    public void rechazarHecho(Context ctx) {}

    public void solicitarModificacion(Context ctx) {}



}

