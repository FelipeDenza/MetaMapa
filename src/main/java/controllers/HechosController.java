package controllers;

import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.Rol;
import dominio.Solicitud.DetectorDeSpam;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import dominio.Usuario;
import dominio.contribuyentePreg.Contribuyente;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.bytebuddy.implementation.bytecode.Throw;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioContribuyentes;
import repositorios.RepositorioHechosDinamicos;
import repositorios.RepositorioSolicitudes;
import repositorios.RepositorioUsuarios;

public class HechosController  implements WithSimplePersistenceUnit {

  public Map<String, Object> mostrarHecho(@NotNull Context ctx) {

    Map<String, Object> model = new HashMap<>();

    withTransaction(() -> {
      String idStr = ctx.pathParam("id");
      Long id = Long.parseLong(idStr);

      RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    HechoDinamico hecho = rp.buscarPorId(id);

    model.put("id", hecho.getId()); //para que lo pueda usar en la solicitud de eliminacion
    model.put("titulo", hecho.getTitulo());
    model.put("descripcion", hecho.getDescripcion());
    model.put("latitud", hecho.getUbicacion().getLatitud());
    model.put("longitud", hecho.getUbicacion().getLongitud());
    model.put("categoria", hecho.getCategoria());
    model.put("fechaDelSuceso", hecho.getFechaDelSuceso());
    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
  });
    return model;
  }

  public void showSolicitudEliminacion(Context ctx) {
    String hechoIdStr = ctx.queryParam("hechoId");
    Long hechoId = Long.parseLong(hechoIdStr);

    Map<String, Object> model = new HashMap<>();
    model.put("hechoId", hechoId);
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    ctx.render("solicitud_eliminacion.hbs", model);
  }

 public void crearSolicitudEliminacion(Context ctx) {
   withTransaction(() -> {
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();
   RepositorioHechosDinamicos repoHechosDinamicos = RepositorioHechosDinamicos.getInstance();

   String hechoIdStr = ctx.formParam("hechoId");
   Long hechoId = Long.parseLong(hechoIdStr);

     HechoDinamico hecho = repoHechosDinamicos.buscarPorId(hechoId);

     //TODO - Como era lo del detector
     //DetectorDeSpam ds = new DetectorDeSpam(null);
     SolicitudEliminacion solicitud = new SolicitudEliminacion(
         hecho.getTitulo(),
         ctx.formParam("motivo"),
         null
     );


     repoSolicitudes.agregar(solicitud);
   });

   ctx.status(201);

 }


  public Map<String, Object>  FormHechoDinamica(Context ctx) {
    Map<String, Object> model = new HashMap<>();
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }



  public void crearHechoDinamico(Context ctx) {



    try {

      withTransaction(() -> {
        RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
        RepositorioUsuarios repoUsuarios = RepositorioUsuarios.getInstance();
        RepositorioContribuyentes repoContribuyentes = RepositorioContribuyentes.getInstance();

      String fechaSucesoStr = ctx.formParam("fechaDelSuceso");
      String latStr = ctx.formParam("latitud");
      String lonStr = ctx.formParam("longitud");
      String categoria = ctx.formParam("categoria");
      String descripcion = ctx.formParam("descripcion");
      String titulo = ctx.formParam("titulo");


      LocalDateTime fechaSuceso = LocalDateTime.parse(fechaSucesoStr);
      double latitud = Double.parseDouble(latStr);
      double longitud = Double.parseDouble(lonStr);
      Ubicacion ubicacion = new Ubicacion(longitud, latitud);




      Long id = ctx.sessionAttribute("user_id");

      Contribuyente cont;

      if (id != null){

        Usuario u = repoUsuarios.buscarPorID(id);

        if (u == null) {

          ctx.status(404).result("Usuario de sesión no válido.");

        }

        cont = repoContribuyentes.buscarPorID(id);

        if (cont == null) {

          cont = new ContribuyenteIdentificado(u.getNombre(), u.getEdad(), u.getId());

          repoContribuyentes.registrar(cont);

        }

      }else{
        //CONTRIBUYENTE ANONIMO
        cont= null;
      }


      HechoDinamico hecho = new HechoDinamico(
          fechaSuceso,
          ubicacion,
          categoria,
          descripcion,
          titulo,
          cont,
          LocalDateTime.now()
      );

      repoHechos.guardar(hecho);

        });

      ctx.status(200).redirect("/home");

    } catch (Exception e) {
      ctx.status(400);
      ctx.result("Error al crear el hecho: " + e.getMessage());
    }
  }



}
