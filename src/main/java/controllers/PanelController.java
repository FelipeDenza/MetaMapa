  package controllers;


  import consenso.consensos.TipoConsenso;
  import dominio.Informacion.Coleccion;
  import dominio.Informacion.Fuente;
  import dominio.Rol;
  import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
  import io.javalin.http.Context;
  import java.util.HashMap;
  import java.util.List;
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

          // 1. Obtener lo que escribió el usuario en la barra
          String busqueda = ctx.queryParam("likeTitulo");
          List<Coleccion> colecciones;

          // 2. Decidir qué buscar
          if (busqueda != null && !busqueda.isEmpty()) {
              // Si hay texto, buscamos filtrado
              colecciones = repoColeccion.buscarPorTitulo(busqueda);
              // Pasamos el valor a la vista para que el input no se borre
              model.put("likeTitulo", busqueda);
          } else {
              // Si no hay texto, traemos todo
              colecciones = repoColeccion.buscarTodas();
          }

          model.put("esAdmin", userRol == Rol.ADMIN);
          model.put("estaLogueado", userRol != null);
          model.put("colecciones", colecciones);

          ctx.render("admin/panel-control.hbs", model);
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


    public void actualizarConfiguracion(Context ctx) {
      System.out.println("➡ Iniciando actualización de configuración...");

      try {
        // 1. Obtener ID de la colección
        Long idColeccion = Long.parseLong(ctx.pathParam("id"));
        Coleccion coleccion = repoColeccion.buscarPorId(idColeccion);

        if (coleccion == null) {
          ctx.status(404).result("Colección no encontrada");
          return;
        }

        // 2. Procesar FUENTE (si se seleccionó una nueva)
        String fuenteIdStr = ctx.formParam("fuente_id");

        // Verificamos que no sea nulo y que no esté vacío (el value="" del select)
        if (fuenteIdStr != null && !fuenteIdStr.isEmpty()) {
          Long idFuente = Long.parseLong(fuenteIdStr);
          Fuente nuevaFuente = repoFuente.findById(idFuente);

          if (nuevaFuente != null) {
            coleccion.setFuente(nuevaFuente);
            System.out.println("✅ Fuente actualizada a: " + nuevaFuente.getNombre());
          }
        }

        // 3. Procesar CONSENSO (usando el nuevo ENUM)
        String consensoStr = ctx.formParam("consenso");

        // Verificamos que no sea nulo y que no esté vacío
        if (consensoStr != null && !consensoStr.isEmpty()) {
          try {
            // Aquí aplicamos lo nuevo: Convertir String -> Enum
            TipoConsenso nuevoConsenso = TipoConsenso.valueOf(consensoStr);
            coleccion.setConsenso(nuevoConsenso);
            System.out.println("✅ Consenso actualizado a: " + nuevoConsenso);
          } catch (IllegalArgumentException e) {
            System.out.println("⚠️ El valor del enum no es válido: " + consensoStr);
          }
        }

        // 4. Guardar cambios en Base de Datos
        repoColeccion.actualizar(coleccion);
        System.out.println("💾 Colección guardada exitosamente.");

        // 5. Redireccionar al detalle (Patrón Post-Redirect-Get para evitar reenvíos)
        // Ojo: Si prefieres tu método antiguo, usa mostrarColeccion(ctx);
        // pero lo ideal es redirect.
        ctx.redirect("/coleccion/" + idColeccion);

      } catch (Exception e) {
        e.printStackTrace();
        ctx.status(500).render("templates/auth/error.hbs",
            Map.of("message", "Error al actualizar la configuración de la colección."));
      }
    }
  }

