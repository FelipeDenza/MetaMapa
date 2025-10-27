package controllers;

import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.Rol;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import dominio.Usuario;
import dominio.contribuyentePreg.Contribuyente;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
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

public class HechosController {

  public void solicitarEliminacionHecho(){

  }

  public Map<String, Object> mostrarHecho(@NotNull Context ctx) {
    String idStr = ctx.pathParam("id");
    Long id = Long.parseLong(idStr);
    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    HechoDinamico hecho = rp.buscarPorId(id);

    Map<String, Object> model = new HashMap<>();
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

    return model;
  }

  // public Map<String, Object> crearHecho (@NotNull Context ctx) {
  //  String idStr = ctx.pathParam("id");
  //  Long id = Long.parseLong(idStr);
  //}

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
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();
    RepositorioHechosDinamicos repoHechosDinamicos = RepositorioHechosDinamicos.getInstance();

    String hechoIdStr = ctx.formParam("hechoId");
    Long hechoId = Long.parseLong(hechoIdStr);

    HechoDinamico hecho= repoHechosDinamicos.buscarPorId(hechoId);


    //  <---->>>   agreagar (o ver si q onda) detector de spam
    SolicitudEliminacion solicitud = new SolicitudEliminacion(
        hecho.getTitulo(),
        ctx.formParam("motivo"),
        null
    );



    repoSolicitudes.agregar(solicitud);
    ctx.result("Solicitud creada correctamente.");
  }

  public void crearHechoDinamico(Context ctx) {
    RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
    RepositorioUsuarios repoUsuarios = RepositorioUsuarios.getInstance();
    RepositorioContribuyentes repoContribuyentes = RepositorioContribuyentes.getInstance();


    try {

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

      Contribuyente cont;

      Long id = ctx.sessionAttribute("user_id");

      if (id != null){

        Usuario u = repoUsuarios.buscarPorID(id);

        if (u == null) {

          throw new Exception("Usuario de sesión no válido.");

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

      ctx.redirect("/home");

    } catch (Exception e) {
      ctx.status(400);
      ctx.result("Error al crear el hecho: " + e.getMessage());
    }
  }



}
