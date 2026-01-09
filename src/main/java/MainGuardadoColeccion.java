import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Solicitud.SolicitudEliminacion;
import fuenteEstatica.FuenteEstatica;
import fuenteEstatica.adaptador.TipoFuenteEstatica;
import fuenteEstatica.utils.Scanner;
import fuenteEstatica.utils.ScannerCSV;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioSolicitudes;

public class MainGuardadoColeccion {

  public static void guardarColeccionFuenteEstatica() {
    // ESTO FUNCIONA GUARDA LA SOLICITUD EN LA TABLA
    // PARA PROBAR HAY QUE CAMBIAR LAS CONGIGS DE LA DB EN persistence.xml
    RepositorioColeccion repo = RepositorioColeccion.getInstance();
    Scanner s = new ScannerCSV();
    FuenteEstatica fuente = new FuenteEstatica("FEMfires-all", "src/test/resources/muertes_viales.csv", TipoFuenteEstatica.MUERTES_VIALES, s);


    CriterioPorCategoria criterioPorCategoria = new CriterioPorCategoria("Incendio");

    CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
        LocalDateTime.of(2093, 1, 1,0,0),
        LocalDateTime.of(2025, 12, 31,0,0)
    );

    Coleccion c = new Coleccion();
    c.crear(
        "w2343242121w212",
        "Colección Muerte Viales FILTRADA",
        "filtro categoria y fecha",
        fuente,
        List.of(criterioPorCategoria,criterioPorFecha),
        null
    );

    try {
      repo.guardar(c);
      System.out.println("¡DATO GUARDADO EN MYSQL!");

    } catch (Exception e) {
      e.printStackTrace();
    }

  }


  public static void main(String[] args) {
    guardarColeccionFuenteEstatica();

    RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();

// 2. Busca la colección (con JOIN FETCH)
    Coleccion coleccion = repoColeccion.buscarPorId(16L); // Busca la Coleccion con ID 1

//    if (coleccion != null) {
//
//
//      System.out.println("Colección encontrada: " + coleccion.getTitulo());
//      System.out.println("Fuente: " + coleccion.getFuente().getUrl()); // Ej: "FuenteEstatica"
//      System.out.println("Criterios: " + coleccion.getCriteriosPertenencia().size());
//
//
//
//
//      List<Hecho> hechos = coleccion.obtenerHechos(false);
//
//
//
//
//      System.out.println("--- Hechos Encontrados (" + hechos.size() + ") ---");
//      for (Hecho hecho : hechos) {
//        System.out.println(hecho.toString()); // O como quieras mostrarlos
//      }
//
//    } else {
//      System.out.println("No se encontró la colección con ese ID.");
//   }
  }
}
