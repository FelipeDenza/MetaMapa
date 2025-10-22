// Importá las clases que necesites

import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
import fuenteDinamica.FuenteDinamica;
import java.time.LocalDateTime;
import java.util.List;
import repositorios.RepositorioHechosDinamicos;

public class PruebaBusquedaHechos {

  public static void main(String[] args) {

    RepositorioHechosDinamicos repo = RepositorioHechosDinamicos.getInstance();

    // --- 1. GUARDAR UN HECHO DE PRUEBA ---

    System.out.println("Guardando un nuevo hecho...");
    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);
    Hecho hecho = new Hecho(
        LocalDateTime.of(2005, 1, 1,0,0),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );

    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica");

    LocalDateTime fecha  = LocalDateTime.now().minusDays(10);

    HechoDinamico hd =  fuente.crearHecho(hecho, null, fecha);



    try {
      repo.guardar(hd);
      fuente.addHechosDinamicos(hd);
      System.out.println("¡Hecho guardado con éxito!");

    } catch (Exception e) {
      System.out.println("Error al guardar el hecho: " + e.getMessage());
      e.printStackTrace();
      return; // Si no pudo guardar, no sigas.
    }


    // --- 2. BUSCAR EL HECHO GUARDADO ---

    String terminoDeBusqueda = "misiones";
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