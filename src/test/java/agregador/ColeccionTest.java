
package agregador;

import dominio.Criterio.CriterioPorCategoria;
import dominio.Criterio.CriterioPorFecha;
import dominio.Criterio.CriterioVacio;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;


import dominio.Informacion.Fuente;
import repositorios.RepositorioSolicitudes;
import repositorios.RepositrioColecciones;
import service.ColeccionService;
import service.SolicitudService;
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

    CriterioPorCategoria criterio = new CriterioPorCategoria("Incendio");
    CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
        LocalDate.of(2025, 1, 1),
        LocalDate.of(2025, 12, 31)
    );

    Coleccion coleccion = new Coleccion(
        "w2343242",
        "Colección prueba",
        "Solo incendios en 2025",
        fuenteMock,
        List.of(criterio, criterioPorFecha)
    );

    List<Hecho> hechos = coleccion.obtenerHechos(List.of());
    System.out.println(hechos);

    assertEquals(2, hechos.size());
//          assertTrue(hechos.stream().allMatch(h -> h.getCategoria().equalsIgnoreCase("Incendio")));
//          assertTrue(hechos.stream().noneMatch(h -> h.getFechaDelSuceso().getYear() != 2025));
  }

  @Test
  public void comoVisualizadorDeseoNavegarTodosLosHechosDeUnaColeccion() {
    Fuente fuenteMock = new StubFuente();

    CriterioVacio criterioVacio = new CriterioVacio();
    Coleccion coleccion = new Coleccion(
        "1",
        "Coleccion prueba",
        "Solo incendios",
        fuenteMock,
        List.of(criterioVacio)
    );
    RepositrioColecciones repoC = new RepositrioColecciones();
    repoC.agregar(coleccion);
    SolicitudService SS = new SolicitudService(new RepositorioSolicitudes(),null);
    ColeccionService CS = new ColeccionService(repoC,SS);

    assertEquals(CS.navegarColeccion(coleccion).size(),fuenteMock.leerHechos().size());
    assertEquals(CS.navegarColeccion(coleccion),fuenteMock.leerHechos());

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
        fuenteMock,
        List.of(criterio));
    RepositrioColecciones repoC = new RepositrioColecciones();
    repoC.agregar(coleccion);
    SolicitudService SS = new SolicitudService(new RepositorioSolicitudes(),null);
    ColeccionService CS = new ColeccionService(repoC,SS);

    Hecho h =  new Hecho(LocalDate.of(2025, 6, 1), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua");
    assertEquals(CS.navegarColeccion(coleccion).size(),1);
    assertEquals(CS.navegarColeccion(coleccion).get(0),h);

//    assertEquals("Incendio en Misiones", filtrados.get(0).getTitulo());
  }

  public class StubFuente implements Fuente {
    @Override
    public List<Hecho> leerHechos() {
      return List.of(
          new Hecho(LocalDate.of(2025, 1, 15), new Ubicacion(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDate.of(2025, 5, 5), new Ubicacion(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDate.of(2024, 3, 10), new Ubicacion(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDate.of(2025, 6, 1), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }
  }


}
