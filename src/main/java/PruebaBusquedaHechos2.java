// Importá las clases que necesites

import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import fuenteDinamica.FuenteDinamica;
import java.time.LocalDateTime;
import java.util.List;
import repositorios.RepositorioHechosDinamicos;

public class PruebaBusquedaHechos2 {

  public static void guardarHechos(RepositorioHechosDinamicos repo) {

    // --- 1. GUARDAR UN NUEVO HECHO DE PRUEBA ---
    System.out.println("Guardando un nuevo hecho...");

    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    // Ubicación ficticia
    Ubicacion ubicacion = new Ubicacion(-34.6037, -58.3816); // Buenos Aires
    Hecho hecho = new Hecho(
        LocalDateTime.of(2010, 5, 15, 14, 30),
        ubicacion,
        "Incendio en biblioteca histórica",
        "Se quemaron más de 200 libros antiguos",
        "Investigación en curso"
    );

    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica");

    LocalDateTime fecha  = LocalDateTime.now().minusDays(5);

    HechoDinamico hd = fuente.crearHecho(hecho, null, fecha);

    try {
      repo.guardar(hd);
      fuente.addHechosDinamicos(hd);
      System.out.println("¡Hecho guardado con éxito!");
    } catch (Exception e) {
      System.out.println("Error al guardar el hecho: " + e.getMessage());
      e.printStackTrace();
      return; // Si no pudo guardar, no sigas.
    }
  }

  public static void main(String[] args) {

    RepositorioHechosDinamicos repo = RepositorioHechosDinamicos.getInstance();

    guardarHechos(repo);

    // --- 2. BUSCAR EL HECHO GUARDADO ---
    String terminoDeBusqueda = "biblioteca";
    System.out.println("\nBuscando hechos con el término: '" + terminoDeBusqueda + "'");

    try {
      List<HechoDinamico> resultados = repo.buscarPorTexto(terminoDeBusqueda);

      if (resultados.isEmpty()) {
        System.out.println("No se encontraron resultados.");
      } else {
        System.out.println("Resultados encontrados (" + resultados.size() + "):");
        for (HechoDinamico hecho1 : resultados) {
          System.out.println("  -> " + hecho1.getTitulo());
        }
      }

    } catch (Exception e) {
      System.out.println("Error al realizar la búsqueda: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
