package controllers;
import com.google.gson.Gson;
import dominio.Informacion.HechoDinamico;
import dominio.Rol;
import dto.HechoParaMapaDTO;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioHechosDinamicos;

public class HomeController implements WithSimplePersistenceUnit {

  Map<String, Object> model = new HashMap<>();

  public Map<String, Object> index(@NotNull Context ctx) {

    withTransaction(() -> {
    String filtroParametro = ctx.queryParam("likeNombre");


    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    List<HechoDinamico> capturas;


    if (filtroParametro == null || filtroParametro.isBlank()) {
      capturas = rp.buscarTodos();
    } else {
      System.out.println(filtroParametro);
      capturas = rp.buscarPorTexto(filtroParametro);
    }
    List<HechoParaMapaDTO> listaParaElMapa = new ArrayList<>();

    for (HechoDinamico hecho : capturas) {

      String titulo = hecho.getTitulo();
      double lat = hecho.getUbicacion().getLatitud();
      double lng = hecho.getUbicacion().getLongitud();


      listaParaElMapa.add(
          new HechoParaMapaDTO(titulo, lat, lng)
      );
    }

    Gson gson = new Gson();
    String capturasJson = gson.toJson(listaParaElMapa);

    System.out.println(capturasJson);

    model.put("filtroActual", filtroParametro);

    model.put("capturas", capturas);

    model.put("capturasJson", capturasJson);

    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    });
    return model;

  }


}

