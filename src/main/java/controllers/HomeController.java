package controllers;
import com.google.gson.Gson;
import dominio.Informacion.HechoDinamico;
import dto.HechoParaMapaDTO;
import io.javalin.http.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioHechosDinamicos;

public class HomeController {


  public Map<String, Object> index(@NotNull Context ctx) {


    String filtroParametro = ctx.queryParam("likeNombre");


    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    List<HechoDinamico> capturas;


    if (filtroParametro == null || filtroParametro.isBlank()) {
      capturas = rp.buscarTodos();
    } else {
      capturas = rp.buscarPorTexto(filtroParametro);
    }
    List<HechoParaMapaDTO> listaParaElMapa = new ArrayList<>();

    for (HechoDinamico hecho : capturas) {

      String titulo = hecho.getTitulo();
      double lat = hecho.getUbicacion().getLatitud(); // Ajusta esto a tus getters
      double lng = hecho.getUbicacion().getLongitud(); // Ajusta esto a tus getters


      listaParaElMapa.add(
          new HechoParaMapaDTO(titulo, lat, lng)
      );
    }

    Gson gson = new Gson();
    String capturasJson = gson.toJson(listaParaElMapa);

    Map<String, Object> model = new HashMap<>();
    System.out.println(capturasJson); // Ahora imprimirá una lista (llena o vacía)

    model.put("filtroActual", filtroParametro);

    model.put("capturas", capturas);

    model.put("capturasJson", capturasJson);
    return model;
  }


//  public  Map<String, Object> mostrarHecho(@NotNull Context ctx) {
//    String filtroParametro = ctx.queryParam("likeNombre");
//  }

}

