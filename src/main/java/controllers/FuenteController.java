package controllers;

import dominio.Informacion.Fuente;
import dominio.Rol;
import fuenteEstatica.FuenteEstatica;
import fuenteEstatica.adaptador.TipoFuenteEstatica;
import fuenteEstatica.utils.Scanner;
import fuenteEstatica.utils.ScannerCSV;
import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.demo.Conexion;
import fuenteProxy.demo.FuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorSistemaExternoEjemplo;
import fuenteProxy.demo.adapter.ConexionGenerica;
import fuenteProxy.demo.adapter.IProveedorDeHechos;
import fuenteProxy.demo.adapter.ProveedorApiJson;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import io.javalin.http.Context;
import io.javalin.http.UploadedFile;
import java.util.HashMap;
import java.util.Map;
import repositorios.RepositorioFuente;
import server.db.Bucket;
import server.db.LocalFileStorage;
import server.db.S3Storage;
import server.db.StorageProvider;

public class FuenteController implements WithSimplePersistenceUnit {
  public void mostrarCamposDinamicos(Context ctx) {


    String tipoFuente = ctx.queryParam("tipoFuente");

    if (tipoFuente == null) {
      ctx.html("");
      return;
    }

    switch (tipoFuente) {
      case "ESTATICA":
        ctx.render("partials/campos-estatica.hbs");
        break;

      case "DEMO":
      case "METAMAPA":
        ctx.render("partials/campos-url.hbs");
        break;

      default:
        ctx.html("");
    }
  }

  public void formFuentes(Context ctx) {
    Map<String, Object> model = new HashMap<>();
    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    ctx.render("/admin/nueva-fuente.hbs", model);
  }


  public void crear(Context ctx) {

    String nombre = ctx.formParam("nombre");
    String tipoFuente = ctx.formParam("tipoFuente");
    RepositorioFuente rf = RepositorioFuente.getInstance();

    try {
      withTransaction(() -> {
        String urlFuente = null;
        TipoFuenteEstatica tipoMapeo = null;
        Fuente fuente = null;


      if ("ESTATICA".equals(tipoFuente)) {

        UploadedFile archivo = ctx.uploadedFile("archivo");
        if (archivo == null || archivo.size() == 0) {
          ctx.status(400).result("Error: Debe seleccionar un archivo para la fuente estática.");
          return;
        }


        // Poner si se quiere que guardar archivos del serivdor
       // StorageProvider bucket = new S3Storage();

        // En desarollo, archivos locales

        StorageProvider bucket = new LocalFileStorage();

        urlFuente = bucket.upload(archivo);


        String tipoMapeoStr = ctx.formParam("tipoMapeo");

        if (tipoMapeoStr == null || tipoMapeoStr.isBlank()) {
          ctx.status(400).result("Error: Debe seleccionar un formato de CSV.");
          return;
        }


        tipoMapeo = TipoFuenteEstatica.valueOf(tipoMapeoStr);



         fuente = new FuenteEstatica(nombre, urlFuente, tipoMapeo, null);

      } else if ("DEMO".equals(tipoFuente)) {
        urlFuente = ctx.formParam("url");

        if (urlFuente == null || urlFuente.isBlank()) {
          ctx.status(400).result("Error: Debe ingresar una URL.");
          return;
        }
        //CONEXION y ADAPTADOR ???????

        Conexion conexion = new ConexionGenerica();

        // Si hay mas deberiamos hacer como en estatica
        AdaptadorFuenteDemo adaptador = new AdaptadorSistemaExternoEjemplo();


        fuente = new FuenteDemo(nombre, urlFuente, conexion, adaptador);


      }else{
        urlFuente = ctx.formParam("url");

        if (urlFuente == null || urlFuente.isBlank()) {
          ctx.status(400).result("Error: Debe ingresar una URL.");
          return;
        }

         fuente = new FuenteMetaMapa(nombre, urlFuente);
      }

      rf.guardar(fuente);
      });
      ctx.redirect("/admin/colecciones");

    } catch (IllegalArgumentException e) {
      ctx.status(400).result("Error: Tipo de fuente o formato no válido.");
    } catch (Exception e) {
      e.printStackTrace();
      ctx.status(500).result("Error interno al crear la fuente: " + e.getMessage());
    }
  }
}
