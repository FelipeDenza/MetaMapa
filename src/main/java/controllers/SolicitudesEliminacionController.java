package controllers;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Rol;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;
import repositorios.RepositorioHechosDinamicos;
import repositorios.RepositorioSolicitudes;

public class SolicitudesEliminacionController implements WithSimplePersistenceUnit {



  public  Map<String, Object> mostrarSolicitudes(Context ctx){
    RepositorioSolicitudes rs = RepositorioSolicitudes.getInstance();
    Map<String, Object> model = new HashMap<>();

    String flash = ctx.sessionAttribute("flash");
    if (flash != null) {
      model.put("flash", flash);
      ctx.sessionAttribute("flash", null);
    }
          List<SolicitudEliminacion> solicitudes = rs.getSolicitudesPendientes();

          List<SolicitudEliminacion> sBloqueados = rs.getTitulosBloqueados();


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

        if (titulo == null || motivo == null) {
          throw new RuntimeException("No se puede crear el solicitud el hecho");
        }

        //TODO - Como era lo del detector
        //DetectorDeSpam ds = new DetectorDeSpam(null);
        SolicitudEliminacion solicitud = new SolicitudEliminacion(
                titulo,
                motivo,
            null
        );


        repoSolicitudes.agregar(solicitud);
      });

      ctx.sessionAttribute("flash", "Se creó la solicitud de eliminación correctamente");

      ctx.redirect("/");
    }catch(Exception e){
      e.printStackTrace();
      ctx.status(500);
    }

  }

  public void aceptarSolicitud(Context ctx) {
    withTransaction(() -> {
      RepositorioSolicitudes repo = RepositorioSolicitudes.getInstance();
      String titulo = ctx.formParam("tituloHecho");
      RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

      SolicitudEliminacion solicitud = repo.buscarPorTitulo(titulo);

      HechoDinamico h = rh.buscarPorTitulo(titulo);


      if(h != null){
        h.rechazar();
        rh.guardar(h);
      }

      if (solicitud != null) {
        solicitud.aceptar();
        repo.agregar(solicitud);
      }
    });

    ctx.sessionAttribute("flash", "Se aceptó la solicitud de eliminación correctamente");

    ctx.redirect("/admin/solicitudes_eliminacion");
  }

  public void rechazarSolicitud(Context ctx) {
    withTransaction(() -> {
      RepositorioSolicitudes repo = RepositorioSolicitudes.getInstance();
      RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

      String titulo = ctx.formParam("tituloHecho");

        SolicitudEliminacion solicitud = repo.buscarPorTitulo(titulo);

      if (solicitud != null) {
        solicitud.rechazar();
        repo.agregar(solicitud);
      }
    });

    ctx.sessionAttribute("flash", "Se rechazó la solicitud de eliminación correctamente");

    ctx.redirect("/admin/solicitudes_eliminacion");
  }



}

