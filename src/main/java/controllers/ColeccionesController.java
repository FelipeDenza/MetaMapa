package controllers;

import dominio.Criterio.Criterio;
import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Rol;
import io.javalin.http.Context;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioFuente;

public class ColeccionesController {


  public void crear(Context ctx) {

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

        //HAY QUE VER EL CASO CUANDO HAY MAS DE 1 FUENTE
        // COMO HACER CON LAS FUENTES DINAMICAS
    if (fuentesIds != null && !fuentesIds.isEmpty()) {
      String primerIdStr = fuentesIds.get(0);
      long id = Long.parseLong(primerIdStr);
      fuente = rf.findById(id);
    } else {

      ctx.status(400).result("Debe seleccionar al menos una fuente");
      return;
    }

    Coleccion nuevaColeccion = new Coleccion();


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
    RepositorioColeccion rc = RepositorioColeccion.getInstance();
    RepositorioFuente rf = RepositorioFuente.getInstance();
    List<Fuente> listaDeFuentes = rf.getAllFuentes();
    Map<String, Object> model = new HashMap<>();


    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("fuentes", listaDeFuentes);
    List<Coleccion> colecciones = rc.buscarTodas();

    System.out.println(colecciones.get(0).getCriteriosPertenencia().get(0));
    System.out.println(colecciones.get(0).getId());


    model.put("colecciones", colecciones);


    return model;

  }

  public void mostrarHechosColeccion(Context ctx) {

    // 1. OBTENER EL ID DE LA URL
    // ctx.pathParamAsClass() es una forma segura de obtener y convertir el ID
    Long idColeccion = ctx.pathParamAsClass("id", Long.class).getOrDefault(null);

    // 2. BUSCAR LA COLECCIÓN
    RepositorioColeccion rc = RepositorioColeccion.getInstance();
    Coleccion coleccion = rc.buscarPorId(idColeccion); // Asumo que tienes findById

    // 3. MANEJAR "NO ENCONTRADO" (Error 404)
    if (coleccion == null) {
      ctx.status(404).result("Colección no encontrada.");
      return; // Detiene la ejecución
    }

    List<Hecho> h = coleccion.obtenerHechos(false);

    // 4. PREPARAR EL MODELO (EL MAP)
    Map<String, Object> model = new HashMap<>();

    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    model.put("hechos", h);
    model.put("coleccion", coleccion);
    model.put("cantidadHechos", h.size());

    // 6. RENDERIZAR LA PLANTILLA
    ctx.render("admin/detalle-coleccion.hbs", model);
  }


}
