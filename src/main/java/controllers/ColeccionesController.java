package controllers;

import agregador.AgregadorF;
import consenso.consensos.TipoConsenso;
import dominio.Criterio.Criterio;
import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Rol;
import dominio.Solicitud.SolicitudEliminacion;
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

    TipoConsenso filtroConsenso = TipoConsenso.valueOf(ctx.formParam("filtroConsenso"));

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
        filtroConsenso
    );


      rc.guardar(nuevaColeccion);
    });


    ctx.sessionAttribute("flash", "Se creó la colección correctamente");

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

      String flash = ctx.sessionAttribute("flash");
      if (flash != null) {
        model.put("flash", flash);
        ctx.sessionAttribute("flash", null);
      }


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
    List<SolicitudEliminacion> bloqueadosS = repoSolicitudes.getTitulosBloqueados();

    List<String> bloqueados = bloqueadosS.stream().map(SolicitudEliminacion::getTituloHecho).toList();
      System.out.println("bloqueados" + bloqueados);


    Coleccion coleccion = rc.buscarPorId(idColeccion);

    boolean esCurada = ctx.queryParamAsClass("modo", String.class).getOrDefault("irrestricto").equals("curado");

    if (coleccion == null) {
      ctx.status(404).result("Colección no encontrada.");
      return;
    }

    int paginaActual = ctx.queryParamAsClass("page", Integer.class).getOrDefault(1);
    final int tam = 50;


      List<Hecho> hechosCompletos = coleccion.obtenerHechos(esCurada, bloqueados);


      int totalHechos = hechosCompletos.size();
      int totalPaginas = (int) Math.ceil((double) totalHechos / tam);
      if (totalPaginas == 0) totalPaginas = 1;

      List<Hecho> hechosPaginados = coleccion.obtenerPagina(
          hechosCompletos,
          paginaActual,
          tam
      );

      boolean tienePaginaAnterior = paginaActual > 1;
      boolean tienePaginaSiguiente = paginaActual < totalPaginas;

      model.put("hechos", hechosPaginados);
      model.put("coleccion", coleccion);
      model.put("cantidadHechos", totalHechos);
      model.put("modoCurado", esCurada);
      model.put("cantHechosPagina", hechosPaginados.size());
      model.put("paginaActual", paginaActual);
      model.put("totalPaginas", totalPaginas);
      model.put("tienePaginaAnterior", tienePaginaAnterior);
      model.put("paginaAnterior", paginaActual - 1);
      model.put("tienePaginaSiguiente", tienePaginaSiguiente);
      model.put("paginaSiguiente", paginaActual + 1);

      Rol userRol = ctx.sessionAttribute("user_rol");

      model.put("esAdmin", userRol == Rol.ADMIN);
      model.put("estaLogueado", userRol != null);
      List<HechoParaMapaDTO> listaParaElMapa = new ArrayList<>();

    for (Hecho hecho : hechosPaginados) {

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
