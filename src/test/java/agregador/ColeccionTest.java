
package agregador;

import agregador.dominio.Criterio.Criterio;
import agregador.dominio.Criterio.CriterioListaHechos;
import agregador.dominio.Criterio.CriterioPorCategoria;
import agregador.dominio.Criterio.CriterioPorFecha;
import agregador.dominio.Informacion.Coleccion;
import agregador.dominio.Informacion.Hecho;


import agregador.dominio.Informacion.Ubicacion;
import agregador.dominio.Informacion.Fuente;
import fuenteEstatica.dominio.FuenteEstatica;
import fuenteEstatica.dominio.adaptador.AdaptadorDesastresNaturales;
import fuenteProxy.dominio.demo.FuenteDemo;
import fuenteProxy.dominio.demo.adapter.AdaptadorSistemaExternoEjemplo;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.security.Provider;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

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



   /*     @Test
        public void comoVisualizadorDeseoNavegarTodosLosHechosDeUnaColeccion() {
          Fuente fuenteMock = new StubFuente();

          CriterioPorCategoria criterio = new CriterioPorCategoria("Incendio");
          Coleccion coleccion = new Coleccion(
              "1",
              "Coleccion prueba",
              "Solo incendios",
              fuenteMock,
              List.of(criterio)
          );
          RepositorioColeccion repoC = new RepositorioColeccion();
          repoC.agregar(coleccion);
          assertEquals(coleccion.obtenerHechos(),fuenteMock.leerHechos().stream().filter(h-> criterios.stream().allMatch(c -> c.aplicaA(h))).toList(););

        }*/



//        @Test
//        public void testHechoBloqueadoPorSolicitud() {
//                FuenteEstatica fuente = new FuenteEstatica("src/test/resources/hechos.csv");
//
//                CriterioPorCategoria criterio = new CriterioPorCategoria(
//                                "Incendio");
//
//                CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
//                        LocalDate.of(2025, 1, 1),
//                        LocalDate.of(2025, 12, 31));
//
//
//                Coleccion coleccion = new Coleccion(
//                                "Colección bloqueada",
//                                "Prueba con bloqueos",
//                                fuente,
//                    List.of(criterioPorFecha,criterio));
//
//                Gestor gestor = new GestorSolicitudes(new ArrayList<>());
//
//                SolicitudEliminacion s = new SolicitudEliminacion("Incendio en Misiones", "Contenido sensible");
//                s.aceptar();
//                gestor.agregar(s);
//                SolicitudEliminacion s2 = new SolicitudEliminacion("Incendio en Bariloche", "Contenido sensible");
//                s2.aceptar();
//                gestor.agregar(s2);
//
//                List<String> titulosBloqueados = gestor.obtenerTitulosBloqueados();
//
//                List<Hecho> hechos = coleccion.obtenerHechos(titulosBloqueados);
//
//                // Solo debe quedar 1 hecho ("Incendio en Cordoba"), estamos bloqueando 2 hechos
//                // ("Incendio en Misiones" y "Incendio en Bariloche")
//                 assertEquals(1, hechos.size());
//                assertEquals("Incendio en Cordoba", hechos.get(0).getTitulo());
//        }

  @Test
  public void testFiltroPorTituloContiene_Misiones() {
    // Setup: hechos de prueba
    Fuente fuenteMock = new StubFuente();

    CriterioPorCategoria criterio = new CriterioPorCategoria(
        "Inundación");

    CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
        LocalDate.of(2025, 1, 1),
        LocalDate.of(2025, 12, 31));

    Coleccion coleccion = new Coleccion(
        "w2343242",
        "Colección bloqueada",
        "Prueba con bloqueos",
        fuenteMock,
        List.of(criterioPorFecha, criterio));


    Criterio filtro = h -> h.getTitulo().toLowerCase().contains("Agua");
    CriterioListaHechos filtroPersonalizado = new CriterioListaHechos(filtro);


    List<Hecho> hechos = coleccion.obtenerHechos(List.of());
    // Aplicar el filtro
    List<Hecho> filtrados = filtroPersonalizado.aplicarSobre(hechos);
    System.out.println(hechos);
    // Verificar resultados
    assertEquals(1, filtrados.size());
//    assertEquals("Incendio en Misiones", filtrados.get(0).getTitulo());
  }

  public class StubFuente implements Fuente {
    @Override
    public List<Hecho> leerHechos() {
      return List.of(
          new Hecho(LocalDate.of(2025, 1, 15), new UbicacionDto(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDate.of(2025, 5, 5), new UbicacionDto(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDate.of(2024, 3, 10), new UbicacionDto(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDate.of(2025, 6, 1), new UbicacionDto(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }
  }


}
