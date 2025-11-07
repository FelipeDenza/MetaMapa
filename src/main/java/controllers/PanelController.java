  package controllers;

  import dominio.Informacion.Coleccion;
  import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
  import io.javalin.http.Context;
  import io.javalin.rendering.template.TemplateUtil;
  import java.util.List;
  import repositorios.RepositorioColeccion;
  import java.util.Map;

  public class PanelController implements WithSimplePersistenceUnit {
    RepositorioColeccion repo = RepositorioColeccion.getInstance();

    public void mostrarPanel(Context ctx) {
      List<Coleccion> colecciones = repo.buscarTodas();

      ctx.render("admin/panel-control.hbs",
          TemplateUtil.model("colecciones", colecciones)
      );
    }

    public void mostrarColeccion(Context ctx) {

      Long id = Long.parseLong(ctx.pathParam("id"));
      Coleccion coleccion = repo.buscarPorId(id);

      System.out.println(coleccion.getTitulo());
      System.out.println(coleccion.getConsenso());
      System.out.println(coleccion.getFuente());

      if (coleccion == null) {
        ctx.status(404).result("Colección no encontrada");
        return;
      }

      Map<String, Object> model = Map.of(
          "coleccion", coleccion,
          "fuente", coleccion.getFuente()
      );

      if (coleccion.getConsenso() != null) {
        model.put("consenso", coleccion.getConsenso());
      } else {
        model.put("consenso", null);
      }


      ctx.render("admin/info-coleccion.hbs", model);
    }








  }