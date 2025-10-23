package controllers;

import dominio.Informacion.HechoDinamico;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioHechosDinamicos;

public class HechosController {

  public void solicitarEliminacionHecho(){

  }

  public Map<String, Object> mostrarHecho(@NotNull Context ctx) {
    String idStr = ctx.pathParam("id");
    Long id = Long.parseLong(idStr);
    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    HechoDinamico hecho = rp.buscarPorId(id);

    Map<String, Object> model = new HashMap<>();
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
}
