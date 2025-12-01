  package controllers;

  import consenso.Factory.ConsensoFactory;
  import consenso.FiltroConsenso;
  import consenso.consensos.TipoConsenso;
  import dominio.Informacion.Coleccion;
  import dominio.Informacion.Fuente;
  import dominio.Rol;
  import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
  import io.javalin.http.Context;
  import io.javalin.rendering.template.TemplateUtil;
  import java.util.HashMap;
  import java.util.List;
  import javax.persistence.EntityManager;
  import repositorios.RepositorioColeccion;
  import java.util.Map;
  import repositorios.RepositorioConsensuados;
  import repositorios.RepositorioFuente;


  public class PanelController implements WithSimplePersistenceUnit {
    RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();
    RepositorioFuente repoFuente = RepositorioFuente.getInstance();
    RepositorioConsensuados repoConsenso= RepositorioConsensuados.getInstance();

    public void mostrarPanel(Context ctx) {
      Map<String, Object> model = new HashMap<>();
      Rol userRol = ctx.sessionAttribute("user_rol");
      List<Coleccion> colecciones = repoColeccion.buscarTodas();

      model.put("esAdmin", userRol == Rol.ADMIN);
      model.put("estaLogueado", userRol != null);
      model.put("colecciones", colecciones);


      ctx.render("admin/panel-control.hbs",model);
    }

    public void mostrarColeccion(Context ctx) {

      Long id = Long.parseLong(ctx.pathParam("id"));
      Coleccion coleccion = repoColeccion.buscarPorId(id);

      if (coleccion == null) {
        ctx.status(404).result("Colección no encontrada");
        return;
      }

      List<Fuente> fuentesDisponibles = repoFuente.getAllFuentes();
      TipoConsenso[] consensosDisponibles = TipoConsenso.values();


      Map<String, Object> model = new HashMap<>();
      Rol userRol = ctx.sessionAttribute("user_rol");

      model.put("esAdmin", userRol == Rol.ADMIN);
      model.put("estaLogueado", userRol != null);
      model.put("coleccion", coleccion);
      model.put("fuente", coleccion.getFuente());
      model.put("fuentesDisponibles", fuentesDisponibles);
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
      System.out.println("➡ Iniciando modificarConsenso...");

      try {
        Long idColeccion = Long.parseLong(ctx.pathParam("id"));
        String tipoSeleccionado = ctx.formParam("consenso");

        System.out.println("📦 ID Colección recibido: " + idColeccion);
        System.out.println("🧩 Tipo de consenso seleccionado (string): " + tipoSeleccionado);

        Coleccion coleccion = repoColeccion.buscarPorId(idColeccion);
        if (coleccion == null) {
          System.out.println("❌ Colección no encontrada.");
          ctx.status(404).result("Colección no encontrada");
          return;
        }

        TipoConsenso tipo = TipoConsenso.valueOf(tipoSeleccionado);
        FiltroConsenso nuevoConsenso = ConsensoFactory.crearConsenso(tipo);

        System.out.println("✅ Convertido a enum: " + tipo);
        System.out.println("🧠 Instancia creada: " + nuevoConsenso.getClass().getSimpleName());

        coleccion.setConsenso(nuevoConsenso);

        System.out.println("💾 Actualizando colección...");
        repoColeccion.actualizar(coleccion);
        System.out.println("🎉 Colección actualizada correctamente.");

        mostrarColeccion(ctx);
      } catch (Exception e) {
        e.printStackTrace();
        System.out.println("🔥 Error general al modificar el consenso de la colección: " + e.getMessage());
        ctx.status(500).result("Error al modificar el consenso de la colección");
      }
    }
  }

