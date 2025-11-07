package controllers;

import Estadisticas.RepositorioEstadisticas;
import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.javalin.http.Context;

public class EstadisticasController implements WithSimplePersistenceUnit {


  public Map<String, Object> mostrarEstadisticas(Context ctx) {


    RepositorioEstadisticas repo = RepositorioEstadisticas.getInstance();

    Map<String, Object> model = new HashMap<>();

    var statCat = repo.categoriaConMasHechos();
    model.put("statCategoria", statCat != null ? statCat.toString() : "Sin datos");

    var statProv = repo.provinciaConMasHechos();
    model.put("statProvincia", statProv != null ? statProv.toString() : "Sin datos");

    var statProvCat = repo.provinciaConMasHechosDeCategoria();
    model.put("statProvCategoria", statProvCat != null ? statProvCat.toString() : "Sin datos");


    var statHora = repo.horaConMasHechosDeCategoria();
    model.put("statHoraCategoria", statHora != null ? statHora.toString() : "Sin datos");

    var cantidadSpam = repo.cantidadSolicitudesSpam();
    model.put("cantidadSolicitudesSpam", cantidadSpam);

    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }
}
