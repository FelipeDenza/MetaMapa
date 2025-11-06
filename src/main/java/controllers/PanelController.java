  package controllers;

  import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
  import io.javalin.http.Context;

  public class PanelController implements WithSimplePersistenceUnit {

    public void mostrarPanel(Context ctx) {
      ctx.render("admin/panel-control.hbs");
    }
  }
