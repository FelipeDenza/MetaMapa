package controllers;
import com.google.gson.Gson;
import dominio.Informacion.Coleccion;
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
import repositorios.RepositorioColeccion;
import repositorios.RepositorioHechosDinamicos;

public class HomeController implements WithSimplePersistenceUnit {


  public Map<String, Object> index(@NotNull Context ctx) {
    Map<String, Object> model = new HashMap<>();

    String filtroParametro = ctx.queryParam("likeNombre");


    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();
    List<Coleccion> c = RepositorioColeccion.getInstance().buscarTodas();
    List<HechoDinamico> capturas;


    if (filtroParametro == null || filtroParametro.isBlank()) {
      capturas = rp.buscarTodos();
    } else {
      capturas = rp.buscarPorTexto(filtroParametro);
    }
    List<HechoParaMapaDTO> listaParaElMapa = new ArrayList<>();
    System.out.println(capturas);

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
    model.put("colecciones", c);
    model.put("capturas", capturas);

    model.put("capturasJson", capturasJson);

    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;

  }





}

