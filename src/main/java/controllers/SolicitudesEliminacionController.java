package controllers;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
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
          //List<String> sBloqueados = rs.getTitulosBloqueados();


          Rol userRol = ctx.sessionAttribute("user_rol");

          model.put("esAdmin", userRol == Rol.ADMIN);
          model.put("estaLogueado", userRol != null);
          model.put("solicitudes", solicitudes);

         // model.put("hechosBloqueados", sBloqueados);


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

      ctx.redirect("/");
    }catch(Exception e){
      e.printStackTrace();
      ctx.status(500);
    }

  }

  //cambiar estado de hecho?

  public void aceptarSolicitud(Context ctx) {
    withTransaction(() -> {
      RepositorioSolicitudes repo = RepositorioSolicitudes.getInstance();
      String titulo = ctx.formParam("tituloHecho");
     System.out.println("titulo" + titulo);
      SolicitudEliminacion solicitud = repo.buscarPorTitulo(titulo);
      System.out.println("solicitud" + solicitud);


      if (solicitud != null) {
        solicitud.aceptar();

      }
    });
    ctx.redirect("/home");
  }

  public void rechazarSolicitud(Context ctx) {
    withTransaction(() -> {
      RepositorioSolicitudes repo = RepositorioSolicitudes.getInstance();
      RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

      String titulo = ctx.formParam("tituloHecho");

        HechoDinamico h = rh.buscarPorTexto(titulo).get(0);

            if(h != null){
              h.rechazar();
            }

        SolicitudEliminacion solicitud = repo.buscarPorTitulo(titulo);
      if (solicitud != null) {
        solicitud.rechazar();
      }
    });
    ctx.redirect("/home");
  }



}

