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
      Long id = Long.parseLong(ctx.formParam("id"));
      Coleccion coleccion = repo.buscarPorId(id);

      if (coleccion == null) {
        ctx.status(404).result("Colección no encontrada");
        return;
      }

      ctx.render("admin/info-coleccion.hbs", Map.of("coleccion", coleccion));
    }






  }