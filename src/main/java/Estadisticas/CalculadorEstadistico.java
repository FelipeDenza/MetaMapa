package Estadisticas;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;
import repositorios.RepositorioFuente;

public class CalculadorEstadistico {


  public EstadisticaCategoria actualizarEstadisticaDeCategoria(List<Hecho> todosLosHechos) {

    String topCategoria = todosLosHechos.stream()
        .collect(Collectors.groupingBy(
            Hecho::getCategoria,
            Collectors.counting()
        ))
        .entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(Map.Entry::getKey)
        .orElse("N/A");

    EstadisticaCategoria nuevaEstadistica = new EstadisticaCategoria(
        topCategoria,
        LocalDateTime.now()
    );


    return nuevaEstadistica;
  }


  public List<EstadisticaHoraPorCategoria> actualizarEstadisticaHoraPorCategoria(List<Hecho> todosLosHechos) {
    Map<String, List<Hecho>> hechosPorCategoria = todosLosHechos.stream()
        .collect(Collectors.groupingBy(Hecho::getCategoria));

    List<EstadisticaHoraPorCategoria> resultados = new ArrayList<>();

    for (Map.Entry<String, List<Hecho>> entry : hechosPorCategoria.entrySet()) {

      String categoriaActual = entry.getKey();
      List<Hecho> hechosDeEstaCategoria = entry.getValue();

      int topHora = hechosDeEstaCategoria.stream()
          .collect(Collectors.groupingBy(
              hecho -> hecho.getFechaDelSuceso().getHour(),
              Collectors.counting()
          ))
          .entrySet().stream()
          .max(Map.Entry.comparingByValue())
          .map(Map.Entry::getKey)
          .orElse(-1);

      EstadisticaHoraPorCategoria nuevaEstadistica = new EstadisticaHoraPorCategoria(
          categoriaActual,
          topHora,
          LocalDateTime.now()
      );

      resultados.add(nuevaEstadistica);

    }
    return resultados;
  }
  // En CalculadorEstadistico.java

  public List<EstadisticaProvinciaPorCategoria> actualizarEstadisticaProvinciaPorCategoria(List<Hecho> todosLosHechos) {

    Map<String, List<Hecho>> hechosPorCategoria = todosLosHechos.stream()
        .collect(Collectors.groupingBy(Hecho::getCategoria));

    List<EstadisticaProvinciaPorCategoria> resultados = new ArrayList<>();

    for (Map.Entry<String, List<Hecho>> entry : hechosPorCategoria.entrySet()) {

      String categoriaActual = entry.getKey();
      List<Hecho> hechosDeEstaCategoria = entry.getValue();

      String topProvincia = hechosDeEstaCategoria.stream()
          .collect(Collectors.groupingBy(
              hecho -> hecho.getUbicacion().getProvincia(),
              Collectors.counting()
          ))
          .entrySet().stream()
          .max(Map.Entry.comparingByValue())
          .map(Map.Entry::getKey)
          .orElse("N/A");

      EstadisticaProvinciaPorCategoria nuevaEstadistica = new EstadisticaProvinciaPorCategoria(
          categoriaActual,
          topProvincia,
          LocalDateTime.now()
      );

      resultados.add(nuevaEstadistica);

      System.out.println("Estadística (Categoría: " + categoriaActual + ") Prov. Top: " + topProvincia);
    }

    return resultados;
  }

// En CalculadorEstadistico.java

  public List<EstadisticaProvinciaPorColeccion> actualizarEstadisticaProvinciaPorColeccion(
      List<Coleccion> todasLasColecciones, List<String> bloqueados) {

    List<EstadisticaProvinciaPorColeccion> resultados = new ArrayList<>();

    for (Coleccion coleccion : todasLasColecciones) {

      List<Hecho> hechosDeLaColeccion = coleccion.obtenerHechos(false, bloqueados);

      String topProvincia = hechosDeLaColeccion.stream()
          .collect(Collectors.groupingBy(
              hecho -> hecho.getUbicacion().getProvincia(),
              Collectors.counting()
          ))
          .entrySet().stream()
          .max(Map.Entry.comparingByValue())
          .map(Map.Entry::getKey)
          .orElse("N/A");

      EstadisticaProvinciaPorColeccion nuevaEstadistica = new EstadisticaProvinciaPorColeccion(
          coleccion,
          LocalDateTime.now(),
          topProvincia
      );

      resultados.add(nuevaEstadistica);

    }

    return resultados;
  }

}