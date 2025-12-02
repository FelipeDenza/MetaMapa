
package agregador;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import consenso.consensos.TipoConsenso;
import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;


import dominio.Informacion.Fuente;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import repositorios.RepositorioConsensuados;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

public class ColeccionTest {

  @Test
  public void testFiltradoPorCategoriaYFecha() {
    Fuente fuenteMock = new StubFuente();

    CriterioPorCategoria criterioPorCategoria = new CriterioPorCategoria("Incendio");
    CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
        LocalDateTime.of(2025, 1, 1,0,0),
        LocalDateTime.of(2025, 12, 31,0,0)
    );

    Coleccion coleccion = new Coleccion();
    coleccion.crear(
        "w2343242",
        "Colección prueba",
        "Solo incendios en 2025",
        fuenteMock,
        List.of(criterioPorCategoria, criterioPorFecha),
       TipoConsenso.SIN_CONSENSO
    );

    List<String> bloqueados = new ArrayList<>();

    List<Hecho> hechos = coleccion.obtenerHechos(true, bloqueados);

    assertEquals(1, hechos.size());
//          assertTrue(hechos.stream().allMatch(h -> h.getCategoria().equalsIgnoreCase("Incendio")));
//          assertTrue(hechos.stream().noneMatch(h -> h.getFechaDelSuceso().getYear() != 2025));
  }

  @Test
  public void comoVisualizadorDeseoNavegarTodosLosHechosDeUnaColeccion() {
    Fuente fuenteMock = new StubFuente();

    Coleccion coleccion = new Coleccion();
    coleccion.crear(
        "1",
        "Coleccion prueba",
        "Solo incendios",
        fuenteMock,
        List.of(),
        TipoConsenso.SIN_CONSENSO
    );
    List<String> bloqueados = new ArrayList<>();
    assertEquals(coleccion.obtenerHechos(true, bloqueados).size(), fuenteMock.leerHechos().size());
    assertEquals(coleccion.obtenerHechos(true,bloqueados ), fuenteMock.leerHechos());
  }

  @Test
  public void testFiltroPorTituloContiene_Misiones() {
    // Setup: hechos de prueba
    Fuente fuenteMock = new StubFuente();

    CriterioPorCategoria criterio = new CriterioPorCategoria(
        "Inundación");

    Coleccion coleccion = new Coleccion();
    coleccion.crear(
        "w2343242",
        "Colección bloqueada",
        "Prueba con bloqueos",
        fuenteMock,
        List.of(criterio),
        TipoConsenso.SIN_CONSENSO
    );

    Hecho h = new Hecho(LocalDateTime.of(2025, 6, 1, 0,0), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua");
    List<String> bloqueados = new ArrayList<>();

    assertEquals(1, coleccion.obtenerHechos(true, bloqueados).size());
    assertEquals(h, coleccion.obtenerHechos(true, bloqueados).get(0));

//    assertEquals("Incendio en Misiones", filtrados.get(0).getTitulo());
  }


//  @Test
//  public void comoVisualizadorNavegoHechosQueUtilicenDiferentesFuentes() {
//    Fuente fuenteMock1 = new StubFuente();
//    Fuente fuenteMock2 = new StubFuente2();
//
//    CriterioPorCategoria criterio = new CriterioPorCategoria("Inundación");
//    AgregadorF agregadorF = new AgregadorF();
//    agregadorF.addFuente(fuenteMock1);
//    agregadorF.addFuente(fuenteMock2);
//
//    Coleccion coleccion = new Coleccion();
//    coleccion.crear(
//        "w2343241",
//        "Colección Prueba",
//        "Prueba con bloqueos",
//        agregadorF,
//        List.of(),
//        new StubConcenso()
//    );
//
//    List<Hecho> listaDeAmbasFuentes = new ArrayList<>();
//    listaDeAmbasFuentes.addAll(fuenteMock1.leerHechos());
//    listaDeAmbasFuentes.addAll(fuenteMock2.leerHechos());
//    List<String> bloqueados = new ArrayList<>();
//
//    List<Hecho> listaColeccion = coleccion.obtenerHechos(false, bloqueados);
//
//    Assertions.assertEquals(listaDeAmbasFuentes.size(), listaColeccion.size());
//    IntStream.range(0, listaDeAmbasFuentes.size())
//        .forEach(i -> Assertions.assertEquals(listaDeAmbasFuentes.get(i), listaColeccion.get(i)));
//
//  }



  public class StubFuente2 extends Fuente {

    @Override
    public List<HechoDinamico> leerHechos() {
      List<Hecho> hechos = new ArrayList<>();
      hechos.add(new Hecho(LocalDateTime.of(2024, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
      hechos.add(new Hecho(LocalDateTime.of(2023, 6, 15,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
      hechos.add(new Hecho(LocalDateTime.of(2022, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
      hechos.add(new Hecho(LocalDateTime.of(2024, 8, 25,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
      hechos.add(new Hecho(LocalDateTime.of(2020, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 10 muertos y 100 hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2020"));
      hechos.add(new Hecho(LocalDateTime.of(2010, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 200 muertos y 200 hectareas afectadas. Ocurrido en El Bolson.", "Incendio forestal El Bolson 2010"));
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


  public static class StubFuente extends Fuente {
    @Override
    public List<HechoDinamico> leerHechos() {
      return List.of(
          new HechoDinamico(LocalDateTime.of(2025, 1, 15,0,0), new Ubicacion(-10, -10, null), "Incendio", "Incendio en bosque", "Fuego 1"),
          new HechoDinamico(LocalDateTime.of(2025, 5, 5,0,0), new Ubicacion(-20, -20, null), "Incendio", "Otro incendio", "Fuego 2"),
          new HechoDinamico(LocalDateTime.of(2024, 3, 10,0,0), new Ubicacion(-30, -30, null), "Incendio", "Año anterior", "Fuego 3"),
          new HechoDinamico(LocalDateTime.of(2025, 6, 1,0,0), new Ubicacion(-40, -40, null), "Inundación", "Otra categoría", "Agua")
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

  public class StubConcenso extends FiltroConsenso {

    public StubConcenso() {}
    public  boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales){
      return true;
    }

    @Override
    public String getNombre() {
      return "stubConcenso";
    }

    public void liberarTabla() {
      // No hace nada, es un stub
    }


   @Override
    public  List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo){
      // Para test: simplemente devolver todos los hechos como si estuvieran consensuados
      return List.of(
          new Hecho(LocalDateTime.of(2025, 1, 15,0,0), new Ubicacion(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDateTime.of(2023, 5, 5,0,0), new Ubicacion(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDateTime.of(2023, 3, 10,0,0), new Ubicacion(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDateTime.of(2025, 6, 1,0,0), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }
  }
}



