package ar.edu.utn.frba.dds;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.FuenteEstatica;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.criterio.CriterioAnd;
import ar.edu.utn.frba.dds.criterio.CriterioPorCategoria;
import ar.edu.utn.frba.dds.criterio.CriterioPorFecha;

import static org.junit.jupiter.api.Assertions.*;

public class ColeccionTest {

        @Test
        public void testFiltradoPorCategoriaYFecha() {
                FuenteEstatica fuente = new FuenteEstatica("src/test/resources/hechos.csv");

                   CriterioPorCategoria criterio = new CriterioPorCategoria(
                                "Incendio");

                CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
                        LocalDate.of(2025, 1, 1),
                        LocalDate.of(2025, 12, 31));

                CriterioAnd criterioPorFechaYCategoria = new CriterioAnd(criterio, criterioPorFecha);


                Coleccion coleccion = new Coleccion(
                                "Colección prueba",
                                "Solo incendios en 2025",
                                fuente,
                                criterioPorFechaYCategoria);

                List<Hecho> hechos = coleccion.obtenerHechos(List.of());

                // Verifica que haya 2 incendios válidos (sin bloqueo)
                assertEquals(3, hechos.size());
                assertTrue(hechos.stream().allMatch(h -> h.getCategoria().equalsIgnoreCase("Incendio")));
        }

        @Test
        public void testHechoBloqueadoPorSolicitud() {
                FuenteEstatica fuente = new FuenteEstatica("src/test/resources/hechos.csv");

                CriterioPorCategoria criterio = new CriterioPorCategoria(
                                "Incendio");

                CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
                        LocalDate.of(2025, 1, 1),
                        LocalDate.of(2025, 12, 31));

                CriterioAnd criterioPorFechaYCategoria = new CriterioAnd(criterio, criterioPorFecha);


                Coleccion coleccion = new Coleccion(
                                "Colección bloqueada",
                                "Prueba con bloqueos",
                                fuente,
                                criterioPorFechaYCategoria);

                GestorSolicitudes gestor = new GestorSolicitudes(new ArrayList<>());

                SolicitudEliminacion s = new SolicitudEliminacion("Incendio en Misiones", "Contenido sensible");
                s.aceptar();
                gestor.agregar(s);
                SolicitudEliminacion s2 = new SolicitudEliminacion("Incendio en Bariloche", "Contenido sensible");
                s2.aceptar();
                gestor.agregar(s2);

                List<String> titulosBloqueados = gestor.obtenerTitulosBloqueados();

                List<Hecho> hechos = coleccion.obtenerHechos(titulosBloqueados);

                // Solo debe quedar 1 hecho ("Incendio en Cordoba"), estamos bloqueando 2 hechos
                // ("Incendio en Misiones" y "Incendio en Bariloche")
                assertEquals(1, hechos.size());
                assertEquals("Incendio en Cordoba", hechos.get(0).getTitulo());
        }

         @Test
    public void testFiltroPorTituloContiene_Misiones() {
        // Setup: hechos de prueba
       FuenteEstatica fuente = new FuenteEstatica("src/test/resources/hechos.csv");

                CriterioPorCategoria criterio = new CriterioPorCategoria(
                                "Incendio");

                CriterioPorFecha criterioPorFecha = new CriterioPorFecha(
                        LocalDate.of(2025, 1, 1),
                        LocalDate.of(2025, 12, 31));

                CriterioAnd criterioPorFechaYCategoria = new CriterioAnd(criterio, criterioPorFecha);


                Coleccion coleccion = new Coleccion(
                                "Colección bloqueada",
                                "Prueba con bloqueos",
                                fuente,
                                criterioPorFechaYCategoria);


        // Los filtros por lo que entendi algo asi nos habia dicho la profe
        Filtro filtro = h -> h.getTitulo().toLowerCase().contains("misiones");
        FiltroPersonalizado filtroPersonalizado = new FiltroPersonalizado(filtro);

        
        GestorSolicitudes gestor = new GestorSolicitudes(new ArrayList<>());

        List<String> titulosBloqueados = gestor.obtenerTitulosBloqueados();

        List<Hecho> hechos = coleccion.obtenerHechos(titulosBloqueados);
        // Aplicar el filtro
        List<Hecho> filtrados = filtroPersonalizado.aplicarSobre(hechos);

        // Verificar resultados
        assertEquals(1, filtrados.size());
        assertEquals("Incendio en Misiones", filtrados.get(0).getTitulo());
    }
}
