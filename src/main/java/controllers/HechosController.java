package controllers;

import dominio.Informacion.HechoDinamico;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioHechosDinamicos;
import repositorios.RepositorioSolicitudes;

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



  public void showHechoNuevo(Context ctx) {
    String hechoIdStr = ctx.queryParam("hechoId");
    Long hechoId = Long.parseLong(hechoIdStr);

    Map<String, Object> model = new HashMap<>();
    model.put("hechoId", hechoId);

    ctx.render("hecho_nuevo.hbs", model);
  }
}
