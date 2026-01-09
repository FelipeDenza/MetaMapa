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
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioHechosDinamicos;

public class HomeController implements WithSimplePersistenceUnit {

  public Map<String, Object> index(@NotNull Context ctx) {
    Map<String, Object> model = new HashMap<>();

    // Flash message
    String flash = ctx.sessionAttribute("flash");
    if (flash != null) {
      model.put("flash", flash);
      ctx.sessionAttribute("flash", null);
    }

    // Parámetros de búsqueda
    String filtroParametro = ctx.queryParam("likeNombre");

    // Nuevo parámetro para ver todos los hechos
    String verTodosParam = ctx.queryParam("verTodos");
    boolean verTodos = verTodosParam != null && verTodosParam.equalsIgnoreCase("true");

    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();
    List<Coleccion> c = RepositorioColeccion.getInstance().buscarTodas();
    List<HechoDinamico> capturas;

    // Aplicar filtro si corresponde
    if (filtroParametro == null || filtroParametro.isBlank()) {
      capturas = rp.buscarTodos();
    } else {
      capturas = rp.buscarPorTexto(filtroParametro);
    }

    // Mostrar solo los últimos 3, excepto si se pidió ver todos
    int max = 3;
    if (!verTodos && capturas.size() > max) {
      capturas = capturas.subList(capturas.size() - max, capturas.size());
    }

    // DTO para mapa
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

    model.put("filtroActual", filtroParametro);
    model.put("colecciones", c);
    model.put("capturas", capturas);
    model.put("capturasJson", capturasJson);

    // Flag para que la vista sepa si mostrar "Ver todos" o "Ver menos"
    model.put("verTodos", verTodos);

    // Info de rol y login
    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }

}
