package controllers;

import repositorios.RepositorioEstadisticas;
import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.HashMap;
import java.util.Map;
import io.javalin.http.Context;

public class EstadisticasController implements WithSimplePersistenceUnit {


  public Map<String, Object> mostrarEstadisticas(Context ctx) {


    RepositorioEstadisticas repo = RepositorioEstadisticas.getInstance();

    Map<String, Object> model = new HashMap<>();

    var statCat = repo.getUltimaEstadisticaCategoria();
    model.put("statCategoria", statCat != null ? statCat.toString() : "Sin datos");


    var statProvCat = repo.getUltimasEstadisticasProvinciaPorCategoria();
    model.put("statProvCategoria", statProvCat != null ? statProvCat.toString() : "Sin datos");


    var statHora = repo.getUltimasEstadisticasHoraPorCategoria();
    model.put("statHoraCategoria", statHora != null ? statHora.toString() : "Sin datos");

    var cantidadSpam = repo.cantidadSolicitudesSpam();
    model.put("cantidadSolicitudesSpam", cantidadSpam);

    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }
}
