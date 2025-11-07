  package controllers;

  import consenso.FiltroConsenso;
  import dominio.Informacion.Coleccion;
  import dominio.Informacion.Fuente;
  import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
  import io.javalin.http.Context;
  import io.javalin.rendering.template.TemplateUtil;
  import java.util.HashMap;
  import java.util.List;
  import repositorios.RepositorioColeccion;
  import java.util.Map;
  import repositorios.RepositorioFuente;
  import repositorios.ConsensosDispoinbles;

  public class PanelController implements WithSimplePersistenceUnit {
    RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();
    RepositorioFuente repoFuente = RepositorioFuente.getInstance();
    ConsensosDispoinbles consensosDispoinbles = new ConsensosDispoinbles();
    public void mostrarPanel(Context ctx) {
      List<Coleccion> colecciones = repoColeccion.buscarTodas();

      ctx.render("admin/panel-control.hbs",
          TemplateUtil.model("colecciones", colecciones)
      );
    }

    public void mostrarColeccion(Context ctx) {

      Long id = Long.parseLong(ctx.pathParam("id"));
      Coleccion coleccion = repoColeccion.buscarPorId(id);

      if (coleccion == null) {
        ctx.status(404).result("Colección no encontrada");
        return;
      }

      List<Fuente> fuentesDisponibles = repoFuente.getAllFuentes();
      List<FiltroConsenso> consensosDisponibles = consensosDispoinbles.todos();

      Map<String, Object> model = new HashMap<>();
      model.put("coleccion", coleccion);
      model.put("fuente", coleccion.getFuente());
      model.put("fuentesDisponibles", fuentesDisponibles);
      model.put("consensosDisponibles", consensosDisponibles);



      if (coleccion.getConsenso() != null) {
        model.put("consenso", coleccion.getConsenso());
      } else {
        model.put("consenso", null);
      }

      if (coleccion.getCriteriosPertenencia() != null) {
        model.put("criteriosPertenencia", coleccion.getCriteriosPertenencia());
      } else {
        model.put("criteriosPertenencia", null);
      }

      ctx.render("admin/info-coleccion.hbs", model);
    }


    public void modificarFuente(Context ctx) {
      try {

        Long idColeccion = Long.parseLong(ctx.pathParam("id"));
        Long idFuente = Long.parseLong(ctx.formParam("fuente_id"));

        Coleccion coleccion = repoColeccion.buscarPorId(idColeccion);
        Fuente fuente = repoFuente.findById(idFuente);

        if (coleccion == null || fuente == null) {
          ctx.status(404).result("Colección o fuente no encontrada");
          return;
        }

        coleccion.setFuente(fuente);

        repoColeccion.actualizar(coleccion);

        mostrarColeccion(ctx);

      } catch (Exception e) {
        e.printStackTrace();
        ctx.status(500).result("Error al modificar la fuente de la colección");
      }
    }

    public void modificarConsenso(Context ctx) {
      try {
        Long idColeccion = Long.parseLong(ctx.pathParam("id"));
        String consensoTitulo = ctx.formParam("consenso_titulo"); // ← usar el nombre, no id

        Coleccion coleccion = repoColeccion.buscarPorId(idColeccion);
        FiltroConsenso consenso = consensosDispoinbles.porNombre(consensoTitulo); // ← busca el consenso por nombre

        if (coleccion == null || consenso == null) {
          ctx.status(404).result("Colección o consenso no encontrado");
          return;
        }

        coleccion.setConsenso(consenso);
        repoColeccion.actualizar(coleccion);

        mostrarColeccion(ctx);

      } catch (Exception e) {
        e.printStackTrace();
        ctx.status(500).result("Error al modificar el consenso de la colección");
      }
    }
  }

