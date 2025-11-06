package controllers;

import agregador.AgregadorF;
import dominio.Criterio.Criterio;
import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import com.google.gson.Gson;
import dominio.Informacion.HechoDinamico;
import dominio.Rol;
import dto.HechoParaMapaDTO;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioFuente;
import repositorios.RepositorioSolicitudes;

public class ColeccionesController  implements WithSimplePersistenceUnit {


  public void crear(Context ctx) {


    withTransaction(() -> {
    RepositorioColeccion rc = RepositorioColeccion.getInstance();
    RepositorioFuente rf = RepositorioFuente.getInstance();

    String titulo = ctx.formParam("titulo");
    String descripcion = ctx.formParam("descripcion");
    String categoria = ctx.formParam("categoria");

    String fechaInicioStr = ctx.formParam("fechaInicio");
    String fechaFinStr = ctx.formParam("fechaFin");


    List<Criterio> criterios = new ArrayList<>();
    if (categoria != null && !categoria.isEmpty()) {
      criterios.add(new CriterioPorCategoria(categoria));
    }

    if (fechaInicioStr != null && !fechaInicioStr.isEmpty() &&
        fechaFinStr != null && !fechaFinStr.isEmpty()) {
      LocalDate inicio = LocalDate.parse(fechaInicioStr);
      LocalDate fin = LocalDate.parse(fechaFinStr);
      LocalDateTime fechaInicio = inicio.atStartOfDay();
      LocalDateTime fechaFin = fin.atTime(23, 59, 59);

      criterios.add(new CriterioPorFecha(fechaInicio, fechaFin));
    }



    List<String> fuentesIds = ctx.formParams("fuentes");

    Fuente fuente = null;

    if (fuentesIds != null && !fuentesIds.isEmpty()) {
        if (fuentesIds.size() == 1) {
          String primerIdStr = fuentesIds.get(0);
          long id = Long.parseLong(primerIdStr);
          fuente = rf.findById(id);
        }else{
          AgregadorF agregador = new AgregadorF();
          for (String idStr : fuentesIds) {
            long id = Long.parseLong(idStr);
            Fuente f = rf.findById(id);
            if (f != null) {
              agregador.addFuente(f);
            }
          }
          fuente = agregador;
        }

    } else {
      ctx.status(400).result("Debe seleccionar al menos una fuente");
      return;
    }

    Coleccion nuevaColeccion = new Coleccion();

    //Esto que seria
    String handle = "sjciwjcjcwe";

    nuevaColeccion.crear(
        handle,
        titulo,
        descripcion,
        fuente,
        criterios,
        null
    );


      rc.guardar(nuevaColeccion);
    });

    ctx.redirect("/admin/colecciones");
  }

  public Map<String, Object> mostrarFormularioCrear(Context ctx) {

    RepositorioFuente rf = RepositorioFuente.getInstance();

    List<Fuente> listaDeFuentes = rf.getAllFuentes();

    Map<String, Object> model = new HashMap<>();

    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("todasLasFuentes", listaDeFuentes);

    return model;
  }

  public Map<String, Object> mostrarColecciones(Context ctx){


    Map<String, Object> model = new HashMap<>();

    withTransaction(() -> {
      RepositorioColeccion rc = RepositorioColeccion.getInstance();
      RepositorioFuente rf = RepositorioFuente.getInstance();
      List<Fuente>  listaDeFuentes = rf.getAllFuentes();



    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("fuentes", listaDeFuentes);
    List<Coleccion> colecciones = rc.buscarTodas();



    model.put("colecciones", colecciones);
  });

    return model;

  }

  public Map<String, Object>  mostrarHechosColeccion(Context ctx) {

    Map<String, Object> model = new HashMap<>();
    withTransaction(() -> {
    Long idColeccion = ctx.pathParamAsClass("id", Long.class).getOrDefault(null);

    RepositorioColeccion rc = RepositorioColeccion.getInstance();
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();

    List<String> bloqueados = repoSolicitudes.getTitulosBloqueados();
      System.out.println("bloqueados" + bloqueados);


    Coleccion coleccion = rc.buscarPorId(idColeccion);

    if (coleccion == null) {
      ctx.status(404).result("Colección no encontrada.");
      return;
    }

    List<Hecho> h = coleccion.obtenerHechos(false, bloqueados);

      System.out.println("h" + h.get(0));

    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("hechos", h);
    model.put("coleccion", coleccion);
    model.put("cantidadHechos", h.size());

    List<HechoParaMapaDTO> listaParaElMapa = new ArrayList<>();

    for (Hecho hecho : h) {

      String titulo = hecho.getTitulo();
      double lat = hecho.getUbicacion().getLatitud();
      double lng = hecho.getUbicacion().getLongitud();

      listaParaElMapa.add(
          new HechoParaMapaDTO(titulo, lat, lng)
      );
    }

    model.put("capturas", listaParaElMapa);

    });
    return model;
  }


}
