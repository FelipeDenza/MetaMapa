package controllers;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.Rol;
import dominio.Solicitud.DetectorDeSpam;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import dominio.Usuario;
import dominio.contribuyentePreg.Contribuyente;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import net.bytebuddy.implementation.bytecode.Throw;
import org.jetbrains.annotations.NotNull;
import repositorios.RepositorioContribuyentes;
import repositorios.RepositorioHechosDinamicos;
import repositorios.RepositorioSolicitudes;
import repositorios.RepositorioUsuarios;
import io.javalin.http.UploadedFile;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class HechosController  implements WithSimplePersistenceUnit {

  public Map<String, Object> mostrarHecho(@NotNull Context ctx) {

    Map<String, Object> model = new HashMap<>();

    withTransaction(() -> {
      String idStr = ctx.pathParam("id");
      Long id = Long.parseLong(idStr);

      RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();

    HechoDinamico hecho = rp.buscarPorId(id);

    model.put("id", hecho.getId()); //para que lo pueda usar en la solicitud de eliminacion
    model.put("titulo", hecho.getTitulo());
    model.put("descripcion", hecho.getDescripcion());
    model.put("latitud", hecho.getUbicacion().getLatitud());
    model.put("longitud", hecho.getUbicacion().getLongitud());
    model.put("categoria", hecho.getCategoria());
    model.put("fechaDelSuceso", hecho.getFechaDelSuceso());
    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
  });
    return model;
  }

  public Map<String, Object>  showSolicitudEliminacion(Context ctx) {
    String hechoIdStr = ctx.queryParam("hechoId");
    Long hechoId = Long.parseLong(hechoIdStr);

    Map<String, Object> model = new HashMap<>();
    model.put("hechoId", hechoId);
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);
    return model;
  }




  public Map<String, Object>  FormHechoDinamica(Context ctx) {
    Map<String, Object> model = new HashMap<>();
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    return model;
  }

  public void crearHechoDinamico(Context ctx) {
    try {
      // --- 1. Obtener Repositorios ---
      RepositorioHechosDinamicos repoHechos = RepositorioHechosDinamicos.getInstance();
      RepositorioUsuarios repoUsuarios = RepositorioUsuarios.getInstance();
      RepositorioContribuyentes repoContribuyentes = RepositorioContribuyentes.getInstance();

      // --- 2. Parseo de Datos (Validación Temprana) ---
      // Si algo aquí falla, se salta al 'catch' antes de la transacción.
      String fechaSucesoStr = ctx.formParam("fechaDelSuceso");
      boolean esAnonimo = Boolean.parseBoolean(ctx.formParam("esAnonimo"));
      String latStr = ctx.formParam("latitud");
      String lonStr = ctx.formParam("longitud");
      String categoria = ctx.formParam("categoria");
      String descripcion = ctx.formParam("descripcion");
      String titulo = ctx.formParam("titulo");
      UploadedFile archivoSubido = ctx.uploadedFile("archivo");

      // Validar que los campos no estén vacíos
      if (fechaSucesoStr == null || latStr == null || lonStr == null || categoria == null) {
        ctx.status(400).result("Faltan parámetros obligatorios (fecha, latitud, longitud, categoría).");
        return;
      }

      // Parseo (puede lanzar DateTimeParseException o NumberFormatException)
      LocalDateTime fechaSuceso = LocalDateTime.parse(fechaSucesoStr);
      double latitud = Double.parseDouble(latStr);
      double longitud = Double.parseDouble(lonStr);
      Ubicacion ubicacion = new Ubicacion(longitud, latitud);

      Long idUsuario = ctx.sessionAttribute("user_id");

      // --- 3. Lógica de Transacción ---
      withTransaction(() -> {
        Contribuyente contribuyenteDelHecho;
        String nombreArchivo = null; // Declarar aquí

        // --- 3a. Lógica de Contribuyente (SIN CTX) ---
        if (!esAnonimo) {
          // Usuario está logueado
          Usuario u = repoUsuarios.buscarPorID(idUsuario);

          if (u == null) {
            // Esto no debería pasar. Abortamos la transacción.
            throw new RuntimeException("Usuario de sesión ID " + idUsuario + " no encontrado en la BD.");
          }

          // Busca si ya existe un contribuyente para este usuario
          Contribuyente contExistente = repoContribuyentes.buscarPorID(idUsuario);
          if (contExistente != null) {
            contribuyenteDelHecho = contExistente;
          } else {
            // No existe, creamos uno nuevo y lo persistimos
            Contribuyente contNuevo = new ContribuyenteIdentificado(u);
            repoContribuyentes.registrar(contNuevo); // Asumo que 'registrar' persiste
            contribuyenteDelHecho = contNuevo;
          }
        } else {
          // Usuario es anónimo
          contribuyenteDelHecho = null; // O new ContribuyenteAnonimo() si lo tienes
        }

        // --- 3b. Lógica de Archivo (Dentro de la TX) ---
//        if (archivoSubido != null ) {
//          Path destino = Path.of("uploads", archivoSubido.filename());
//          try (InputStream input = archivoSubido.content()) {
//            Files.createDirectories(destino.getParent());
//            Files.copy(input, destino, StandardCopyOption.REPLACE_EXISTING);
//            nombreArchivo = archivoSubido.filename();
//          } catch (IOException e) {
//            // Si falla la copia del archivo, abortamos la transacción
//            throw new RuntimeException("Error al guardar el archivo.", e);
//          }
//        }

        // --- 3c. Crear y Guardar el Hecho ---
        HechoDinamico hecho = new HechoDinamico(
            fechaSuceso,
            ubicacion,
            categoria,
            descripcion,
            titulo,
            contribuyenteDelHecho, // Es el existente, el nuevo, o null
            LocalDateTime.now(),
            nombreArchivo        // Es el nombre del archivo o null
        );

        repoHechos.guardar(hecho);
      });

      // --- 4. Éxito ---
      // Solo llegamos aquí si withTransaction() se completó sin excepciones
      ctx.status(200).redirect("/home");

    } catch (DateTimeParseException | NumberFormatException e) {
      // --- 5. Error de Parseo (Error del Cliente) ---
      ctx.status(400).result("Error en el formato de los datos: " + e.getMessage());
    } catch (Exception e) {
      // --- 6. Error General (Error del Servidor) ---
      e.printStackTrace(); // ¡Importante! Para ver el error en la consola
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

    RepositorioHechosDinamicos rp = RepositorioHechosDinamicos.getInstance();
    List<HechoDinamico> todosMisHechos = rp.buscarPorUsuario(userId);
   System.out.println("A evaluar es: " + todosMisHechos);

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
//    System.out.println("A evaluar es: " + aEvaluar);
    model.put("a_evaluar", aEvaluar);
    model.put("a_modificar", aModificar);
    model.put("aceptados", aceptados);
    model.put("rechazados", rechazados);


    ctx.render("historial-hechos.hbs", model);
  }


  public void mostrarHechosPendientes(Context ctx) {

    RepositorioHechosDinamicos repo = RepositorioHechosDinamicos.getInstance();

    // Usamos la nueva consulta optimizada
    List<HechoDinamico> pendientes = repo.buscarPendientesConAutor();

    Map<String, Object> model = new HashMap<>();
    model.put("hechosPendientes", pendientes);

    Rol userRol = ctx.sessionAttribute("user_rol");
    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    ctx.render("admin/admin-hechos.hbs", model);
  }

}
