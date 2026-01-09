package controllers;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.Rol;
import dominio.Solicitud.SolicitudEliminacion;
import dominio.Usuario;
import dominio.contribuyentePreg.Contribuyente;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import org.hibernate.boot.model.source.spi.EmbeddableSourceContributor;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioContribuyentes;
import repositorios.RepositorioHechosDinamicos;
import dominio.Informacion.Ubicacion.Provincias;
import io.javalin.http.UploadedFile;
import repositorios.RepositorioUsuarios;
import server.db.Bucket;

public class HechosController  implements WithSimplePersistenceUnit {

  public Map<String, Object> mostrarHecho(@NotNull Context ctx) {

    Map<String, Object> model = new HashMap<>();

    withTransaction(() -> {
      String idStr = ctx.pathParam("id");
      Long id = Long.parseLong(idStr);

      RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    HechoDinamico hecho = rp.buscarPorId(id);


      Contribuyente autor = hecho.getAutor();

      String nombreAutor;

      if (hecho.esAnonimo()) {
        nombreAutor = "Anónimo";
      } else {
        nombreAutor = ((ContribuyenteIdentificado) autor).getNombre();
      }

    model.put("autor", nombreAutor);
    model.put("id", hecho.getId());
    model.put("titulo", hecho.getTitulo());
    model.put("descripcion", hecho.getDescripcion());
    model.put("latitud", hecho.getUbicacion().getLatitud());
    model.put("longitud", hecho.getUbicacion().getLongitud());
    model.put("categoria", hecho.getCategoria());
    model.put("fechaDelSuceso", hecho.getFechaDelSuceso());
    model.put("nombreArchivo", hecho. getNombreArchivo());
    model.put("esAnonimo", hecho.esAnonimo());

      System.out.println("==============================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================" );

      System.out.println("autor: " + nombreAutor);
      System.out.println("id: " + hecho.getId());
      System.out.println("titulo: " + hecho.getTitulo());
      System.out.println("descripcion: " + hecho.getDescripcion());
      System.out.println("latitud: " + hecho.getUbicacion().getLatitud());
      System.out.println("longitud: " + hecho.getUbicacion().getLongitud());
      System.out.println("categoria: " + hecho.getCategoria());
      System.out.println("fechaDelSuceso: " + hecho.getFechaDelSuceso());
      System.out.println("nombreArchivo: " + hecho.getNombreArchivo());
      System.out.println("esAnonimo: " + hecho.esAnonimo());


      Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
  });
    return model;
  }

  public Map<String, Object>  showSolicitudEliminacion(Context ctx) {
    String tituloDelHecho = ctx.queryParam("tituloDelHecho");

    Map<String, Object> model = new HashMap<>();
    model.put("tituloDelHecho", tituloDelHecho);
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }

  public Map<String, Object> FormHechoDinamica(Context ctx) {
    Map<String, Object> model = new HashMap<>();
    Rol userRol = ctx.sessionAttribute("user_rol");

    String ahora = LocalDateTime.now().toString().substring(0,16);
    model.put("fechaActual", ahora);

    model.put("provincias", Provincias.values());

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }

  public void crearHechoDinamico(Context ctx) {
    try {
      RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
      RepositorioUsuarios repoUsuarios = RepositorioUsuarios.getInstance();
      RepositorioContribuyentes repoContribuyentes = RepositorioContribuyentes.getInstance();
      Bucket bucket = Bucket.getInstance();



      String fechaSucesoStr = ctx.formParam("fechaDelSuceso");
      boolean esAnonimo = Boolean.parseBoolean(ctx.formParam("esAnonimo"));
      String latStr = ctx.formParam("latitud");
      String lonStr = ctx.formParam("longitud");
      String categoria = ctx.formParam("categoria");
      String descripcion = ctx.formParam("descripcion");
      String titulo = ctx.formParam("titulo");
      String provincia = ctx.formParam("provincia");
      UploadedFile archivoSubido = ctx.uploadedFile("archivo");

      if (fechaSucesoStr == null || latStr == null || lonStr == null || categoria == null) {
        ctx.status(400).result("Faltan parámetros obligatorios (fecha, latitud, longitud, categoría).");
        return;
      }

      LocalDateTime fechaSuceso = LocalDateTime.parse(fechaSucesoStr);
      double latitud = Double.parseDouble(latStr);
      double longitud = Double.parseDouble(lonStr);
      Ubicacion ubicacion = new Ubicacion(longitud, latitud, provincia);

      Long idUsuario = ctx.sessionAttribute("user_id");

      withTransaction(() -> {
        Contribuyente contribuyenteDelHecho;



              if (!esAnonimo) {
                  Usuario u = repoUsuarios.buscarPorID(idUsuario);

                  if (u == null) {
                      throw new RuntimeException("Usuario de sesión ID " + idUsuario + " no encontrado en la BD.");
                  }

                  Contribuyente contExistente = repoContribuyentes.buscarPorID(idUsuario);
                  if (contExistente != null) {
                      contribuyenteDelHecho = contExistente;
                  } else {
                      Contribuyente contNuevo = new ContribuyenteIdentificado(u);
                      repoContribuyentes.registrar(contNuevo);
                      contribuyenteDelHecho = contNuevo;
                  }
              } else {
                  // Usuario es anónimo
                  contribuyenteDelHecho = null;
              }


        String urlDeImagen = null;

        System.out.println("URL de imagen: " + archivoSubido);

        if (archivoSubido != null && archivoSubido.size() > 0) {

            urlDeImagen = bucket.uploadAndGetURL(archivoSubido);
        }


        HechoDinamico hecho = new HechoDinamico(
            fechaSuceso,
            ubicacion,
            categoria,
            descripcion,
            titulo,
            contribuyenteDelHecho,
            LocalDateTime.now(),
            urlDeImagen
        );

        ctx.sessionAttribute("flash", "Se envió la solicitud correctamente");
        repoHechos.guardar(hecho);
      });


      ctx.status(200).redirect("/home");

    } catch (DateTimeParseException | NumberFormatException e) {
      ctx.status(400).result("Error en el formato de los datos: " + e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      ctx.status(500).result("Error interno al crear el hecho: " + e.getMessage());
    }
  }

  public void mostrarHistorialUsuario(Context ctx) {
    Long userId = ctx.sessionAttribute("user_id");

    if (userId == null) {
      ctx.redirect("/login?error=unauthorized");
      return;
    }

    Map<String, Object> model = new HashMap<>();
    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    String flash = ctx.sessionAttribute("flash");
    if (flash != null) {
      model.put("flash", flash);
      ctx.sessionAttribute("flash", null);
    }

    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();
    List<HechoDinamico> todosMisHechos = rp.buscarPorUsuario(userId);

    List<HechoDinamico> aEvaluar = new ArrayList<>();
    List<HechoDinamico> aModificar = new ArrayList<>();
    List<HechoDinamico> aceptados = new ArrayList<>();
    List<HechoDinamico> rechazados = new ArrayList<>();

    if (!todosMisHechos.isEmpty()){
     aEvaluar = todosMisHechos.stream()
        .filter(h -> h.getEstado() == EstadoHechoDinamico.AEVALUAR)
        .collect(Collectors.toList());

     aModificar = todosMisHechos.stream()
        .filter(h -> h.getEstado() == EstadoHechoDinamico.AMODIFICAR)
        .collect(Collectors.toList());

    aceptados = todosMisHechos.stream()
        .filter(h -> h.getEstado() == EstadoHechoDinamico.ACEPTADO)
        .collect(Collectors.toList());

     rechazados = todosMisHechos.stream()
        .filter(h -> h.getEstado() == EstadoHechoDinamico.RECHAZADO)
        .collect(Collectors.toList());

}

    model.put("a_evaluar", aEvaluar);
    model.put("a_modificar", aModificar);
    model.put("aceptados", aceptados);
    model.put("rechazados", rechazados);


    ctx.render("historial-hechos.hbs", model);
  }

  public Map<String, Object> mostrarHechosPendientes(Context ctx) {

    RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
    List<HechoDinamico> hechos = repoHechos.buscarPendientesConAutor();

    List<Map<String, Object>> hechosParaMostrar = new ArrayList<>();

    for (HechoDinamico h : hechos) {
      Map<String, Object> hm = new HashMap<>();

      hm.put("id", h.getId());
      hm.put("titulo", h.getTitulo());
      hm.put("descripcion", h.getDescripcion());
      hm.put("categoria", h.getCategoria());
      hm.put("fechaDelSuceso", h.getFechaDelSuceso());
      hm.put("ubicacion", h.getUbicacion());
      hm.put("nombreArchivo", h.getNombreArchivo());
      hm.put("esAnonimo", h.esAnonimo());
      hm.put("autor", h.esAnonimo() ? "Anónimo" : ((ContribuyenteIdentificado) h.getAutor()).getNombre());

      hechosParaMostrar.add(hm);
    }

    Map<String, Object> model = new HashMap<>();
    model.put("hechosPendientes", hechosParaMostrar);

    String nombreUsuario = ctx.sessionAttribute("user_name"); // puede ser null
    Rol rolUsuario = ctx.sessionAttribute("user_rol");
    Long idUsuario = ctx.sessionAttribute("user_id");



    model.put("usuario", nombreUsuario);
    model.put("user_rol", rolUsuario);

    model.put("estaLogueado", rolUsuario != null || idUsuario != null);

    model.put("esAdmin", rolUsuario == Rol.ADMIN);

    model.put("flash", ctx.sessionAttribute("flash"));
    ctx.sessionAttribute("flash", null);

    ctx.render("admin/admin-hechos.hbs", model);
    return model;
  }

  public void aceptarHecho(Context ctx) {
    try{
      withTransaction(() -> {
        RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

        String idStr = ctx.pathParam("id");
        Long id = Long.parseLong(idStr);

        if (id == null) {
          throw new RuntimeException("Hecho no encontrado con id: " + id);
        }

        HechoDinamico h = rh.buscarPorId(id);

        if (h == null) {
          throw new RuntimeException("Hecho no encontrado con id: " + id);
        }

        h.aceptar();

        rh.cambiarEstadoHecho(h);

      });

      ctx.sessionAttribute("flash", "Hecho aceptado");

      ctx.redirect("/admin/solicitudes_hechos");
    }catch(Exception e){
      e.printStackTrace();
      ctx.status(500);
    }
  }

  public void solicitarModificacion(Context ctx) {
    try {
      withTransaction(() -> {
        RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

        Long id = Long.parseLong(ctx.pathParam("id"));
        String comentario = ctx.formParam("comentarioAdmin"); // ← CORREGIDO

        HechoDinamico h = rh.buscarPorId(id);

        if (h == null) {
          throw new RuntimeException("Hecho no encontrado con id: " + id);
        }

        h.aceptarConCambios(comentario);

        rh.cambiarEstadoHecho(h);
      });

      ctx.sessionAttribute("flash", "Hecho devuelto para modificaciones");
      ctx.redirect("/admin/solicitudes_hechos");

    } catch (Exception e) {
      e.printStackTrace();
      ctx.status(500);
    }
  }


  public void rechazarHecho(Context ctx) {
    try{
      withTransaction(() -> {
        RepositorioHechosDinamicos rh = RepositorioHechosDinamicos.getInstance();

        String idStr = ctx.pathParam("id");
        Long id = Long.parseLong(idStr);

        HechoDinamico h = rh.buscarPorId(id);

        if (h == null) {
          throw new RuntimeException("Hecho no encontrado con id: " + id);
        }

        h.rechazar();

        rh.cambiarEstadoHecho(h);

      });

      ctx.sessionAttribute("flash", "Hecho rechazado");

      ctx.redirect("/admin/solicitudes_hechos");}
    catch(Exception e){
      e.printStackTrace();
      ctx.status(500);
    }
  }

  public void mostrarFormularioEdicion(Context ctx) {
    try {
      Long id = ctx.pathParamAsClass("id", Long.class).getOrDefault(null);

      RepositorioHechosDinamicos repo = RepositorioHechosDinamicos.getInstance();
      HechoDinamico hecho = repo.buscarPorId(id);

      if (hecho == null) {
        ctx.status(404).result("Hecho no encontrado");
        return;
      }

      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
      String fechaFormateada = hecho.getFechaDelSuceso().format(formatter);


      Map<String, Object> model = new HashMap<>();
      model.put("id", hecho.getId());
      model.put("titulo", hecho.getTitulo());
      model.put("descripcion", hecho.getDescripcion());
      model.put("categoria", hecho.getCategoria());
      model.put("fechaDelSuceso", fechaFormateada); //
      model.put("provincia", hecho.getUbicacion().getProvincia().toString());
      model.put("latitud", hecho.getUbicacion().getLatitud());
      model.put("longitud", hecho.getUbicacion().getLongitud());
      model.put("nombreArchivo", hecho.getNombreArchivo());

      List<Map<String, Object>> provinciasList = new ArrayList<>();
      for (Provincias p : Provincias.values()) {
        Map<String, Object> item = new HashMap<>();
        item.put("nombre", p.name());
        item.put("selected", p.name().equals(hecho.getUbicacion().getProvincia().toString()));
        provinciasList.add(item);
      }

      model.put("provincias", provinciasList);


      model.put("fechaActual", LocalDateTime.now().format(formatter));

      ctx.render("editar-hecho.hbs", model);

    } catch (Exception e) {
      e.printStackTrace();
      ctx.status(500).result("Error mostrando formulario: " + e.getMessage());
    }
  }

  public void editarHechoDinamico(Context ctx) {
    try {

      Long idHecho = Long.parseLong(ctx.pathParam("id"));
      RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
      RepositorioUsuarios repoUsuarios = RepositorioUsuarios.getInstance();
      RepositorioContribuyentes repoContribuyentes = RepositorioContribuyentes.getInstance();
      Bucket bucket = Bucket.getInstance();

      HechoDinamico hecho = repoHechos.buscarPorId(idHecho);
      if (hecho == null) {
        ctx.status(404).result("Hecho no encontrado.");
        return;
      }

      // --- PARAMS DEL FORM ---
      String fechaSucesoStr = ctx.formParam("fechaDelSuceso");
      String latStr = ctx.formParam("latitud");
      String lonStr = ctx.formParam("longitud");
      String categoria = ctx.formParam("categoria");
      String descripcion = ctx.formParam("descripcion");
      String titulo = ctx.formParam("titulo");
      String provincia = ctx.formParam("provincia");
      boolean esAnonimo = Boolean.parseBoolean(ctx.formParam("esAnonimo"));
      UploadedFile archivoSubido = ctx.uploadedFile("archivo");

      LocalDateTime fechaSuceso = LocalDateTime.parse(fechaSucesoStr);
      double latitud = Double.parseDouble(latStr);
      double longitud = Double.parseDouble(lonStr);

      Ubicacion nuevaUbicacion = new Ubicacion(longitud, latitud, provincia);

      Long idUsuario = ctx.sessionAttribute("user_id");
      Usuario usuario = repoUsuarios.buscarPorID(idUsuario);

      // --- REAL EDIT: una sola transacción ---
      repoHechos.editarHecho(em -> {

        HechoDinamico h = em.find(HechoDinamico.class, idHecho);

        // --- actualizar datos del hecho ---
        h.setFecha(fechaSuceso);
        h.setTitulo(titulo);
        h.setDescripcion(descripcion);
        h.setCategoria(categoria);
        h.setUbicacion(nuevaUbicacion);

        // --- manejar archivo ---
        if (archivoSubido != null && archivoSubido.size() > 0) {

          // opcional: borrar el archivo viejo del bucket
          // bucket.delete(h.getNombreArchivo());

          String nuevaURL = bucket.uploadAndGetURL(archivoSubido);
          h.setNombreArchivo(nuevaURL);
        }

        // --- manejar autor / anonimato ---
        if (esAnonimo) {
          h.setAutor(null);
        } else {
          Contribuyente c = repoContribuyentes.buscarPorID(idUsuario);
          if (c == null) {
            c = new ContribuyenteIdentificado(usuario);
            repoContribuyentes.registrar(c);
          }
          h.setAutor(c);
        }

        // --- reinicia estado ---
        h.setEstado(EstadoHechoDinamico.AEVALUAR);
        h.setFecha(LocalDateTime.now());
      });

      ctx.sessionAttribute("flash", "Modificaciones enviadas a revisión.");
      ctx.redirect("/user/mis_hechos");

    } catch (Exception e) {
      e.printStackTrace();
      ctx.status(500).result("Error interno al modificar el hecho: " + e.getMessage());
    }
  }



}


