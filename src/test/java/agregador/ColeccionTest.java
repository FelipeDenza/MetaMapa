
package agregador;

import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;


import dominio.Informacion.Fuente;
import java.util.ArrayList;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Assertions;
import repositorios.RepositorioSolicitudes;
import repositorios.RepositorioColecciones;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

public class ColeccionTest {

  @Test
  public void testFiltradoPorCategoriaYFecha() {
    Fuente fuenteMock = new StubFuente();

    CriterioPorCategoria criterioPorCategoria = new CriterioPorCategoria("Incendio");
    CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
        LocalDate.of(2025, 1, 1),
        LocalDate.of(2025, 12, 31)
    );

    Coleccion coleccion = new Coleccion(
        "w2343242",
        "Colección prueba",
        "Solo incendios en 2025",
        List.of(fuenteMock),
        List.of(criterioPorCategoria, criterioPorFecha),
        null,
        new StubConcenso()

    );

    List<Hecho> hechos = coleccion.obtenerHechos(true);

    assertEquals(2, hechos.size());
//          assertTrue(hechos.stream().allMatch(h -> h.getCategoria().equalsIgnoreCase("Incendio")));
//          assertTrue(hechos.stream().noneMatch(h -> h.getFechaDelSuceso().getYear() != 2025));
  }

  @Test
  public void comoVisualizadorDeseoNavegarTodosLosHechosDeUnaColeccion() {
    Fuente fuenteMock = new StubFuente();

    Coleccion coleccion = new Coleccion(
        "1",
        "Coleccion prueba",
        "Solo incendios",
        List.of(fuenteMock),
        List.of(),
        null,
        new StubConcenso()

    );

    assertEquals(coleccion.obtenerHechos(true).size(), fuenteMock.leerHechos().size());
    assertEquals(coleccion.obtenerHechos(true), fuenteMock.leerHechos());
  }

  @Test
  public void testFiltroPorTituloContiene_Misiones() {
    // Setup: hechos de prueba
    Fuente fuenteMock = new StubFuente();

    CriterioPorCategoria criterio = new CriterioPorCategoria(
        "Inundación");

    Coleccion coleccion = new Coleccion(
        "w2343242",
        "Colección bloqueada",
        "Prueba con bloqueos",
        List.of(fuenteMock),
        List.of(criterio),
        null,
        new StubConcenso()
    );

    Hecho h = new Hecho(LocalDate.of(2025, 6, 1), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua");

    assertEquals(1, coleccion.obtenerHechos(true).size());
    assertEquals(h, coleccion.obtenerHechos(true).get(0));

//    assertEquals("Incendio en Misiones", filtrados.get(0).getTitulo());
  }


  @Test
  public void comoVisualizadorNavegoHechosQueUtilicenDiferentesFuentes() {
    Fuente fuenteMock1 = new StubFuente();
    Fuente fuenteMock2 = new StubFuente2();

    CriterioPorCategoria criterio = new CriterioPorCategoria("Inundación");

    Coleccion coleccion = new Coleccion(
        "w2343241",
        "Colección Prueba",
        "Prueba con bloqueos",
        List.of(fuenteMock1, fuenteMock2),
        List.of(),
        null,
        new StubConcenso()
    );

    List<Hecho> listaDeAmbasFuentes = new ArrayList<>();
    listaDeAmbasFuentes.addAll(fuenteMock1.leerHechos());
    listaDeAmbasFuentes.addAll(fuenteMock2.leerHechos());

    List<Hecho> listaColeccion = coleccion.obtenerHechos(false);

    Assertions.assertEquals(listaDeAmbasFuentes.size(), listaColeccion.size());
    IntStream.range(0, listaDeAmbasFuentes.size())
        .forEach(i -> Assertions.assertEquals(listaDeAmbasFuentes.get(i), listaColeccion.get(i)));

  }



  public class StubFuente2 implements Fuente {

    @Override
    public List<Hecho> leerHechos() {
      List<Hecho> hechos = new ArrayList<>();
      hechos.add(new Hecho(LocalDate.of(2024, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
      hechos.add(new Hecho(LocalDate.of(2023, 6, 15), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
      hechos.add(new Hecho(LocalDate.of(2022, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
      hechos.add(new Hecho(LocalDate.of(2024, 8, 25), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
      hechos.add(new Hecho(LocalDate.of(2020, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 10 muertos y 100 hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2020"));
      hechos.add(new Hecho(LocalDate.of(2010, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 200 muertos y 200 hectareas afectadas. Ocurrido en El Bolson.", "Incendio forestal El Bolson 2010"));
      return hechos;
    }

    @Override
    public boolean esExterna() {
      return false;
    }

    @Override
    public String getNombre() {
      return "Cacho";
    }
  }


  public static class StubFuente implements Fuente {
    @Override
    public List<Hecho> leerHechos() {
      return List.of(
          new Hecho(LocalDate.of(2025, 1, 15), new Ubicacion(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDate.of(2025, 5, 5), new Ubicacion(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDate.of(2024, 3, 10), new Ubicacion(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDate.of(2025, 6, 1), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }

    @Override
    public boolean esExterna() {
      return false;
    }

    @Override
    public String getNombre() {
      return "StubFuente";
    }

  }

  public class StubConcenso implements Concenso {

    @Override
    public void setCantidadFuentesTotales(int cantidadFuentesTotales) {
      // No hace nada, es un stub
    }

    @Override
    public void agregarHechos(List<Hecho> hechos, Fuente fuente) {
      // No hace nada, es un stub
    }

    @Override
    public void liberarTabla() {
      // No hace nada, es un stub
    }

    @Override
    public List<Hecho> devolverHechosConcensuados() {
      // Para test: simplemente devolver todos los hechos como si estuvieran consensuados
      return List.of(
          new Hecho(LocalDate.of(2025, 1, 15), new Ubicacion(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDate.of(2025, 5, 5), new Ubicacion(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDate.of(2024, 3, 10), new Ubicacion(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDate.of(2025, 6, 1), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }
   }
  }



