package ar.edu.utn.frba.dds;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Persona.Contribuyente;
import ar.edu.utn.frba.dds.Persona.Visualizador;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import ar.edu.utn.frba.dds.Persona.Administrador;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HechosTest {

  // @Test
  // public void fuentePruebasSeCargaCorrectamente() {
  //   Administrador admin = adminJuan();
  //   List<Hecho> hechosLeidos = admin.leerHechosDeArchivo("src/test/resources/fuentePrueba1.cvs");
  //   assertFalse(hechosLeidos.isEmpty());
  // }

  // @Test
  // public void adminCreaColeccionCorrectamente() {
  //   Administrador admin = adminJuan();
  //   Coleccion coleccionAdmin = admin.crearColeccion("Incendios", "Incendios forestales ocurridos en Argentina","src/test/resources/fuentePrueba1.cvs");
  //   //assertEquals("Incendios", coleccionAdmin.getTitulo());
  //   //assertEquals("Incendios forestales ocurridos en Argentina", coleccionAdmin.getDescripcion());
  //   assertEquals(6, coleccionAdmin.getHechos().size());
  // }

  // @Test
  // public void ColeccionCVSCoincideElPrimerTitulo() {
  //   Coleccion incendios = incendiosForestales();
  //   Visualizador usuario = guest();
  //   List<Hecho> hechos = usuario.navegarHechos(incendios);
  //   assertEquals("Incendio forestal Bariloche 2024", hechos.get(0).getTitulo());
  // }

  // @Test
  // public void filtroTituloYDescCorrectamente() {
  //   Visualizador usuario = guest();
  //   Coleccion hechosVarios = coleccionVacia();
  //   hechosVarios.agregarHecho(incendioBariloche());
  //   hechosVarios.agregarHecho(incendioNeuquen());
  //   hechosVarios.agregarHecho(accidenteAereo());

  //   Filtro filtro = new Filtro();
  //   filtro.porTitulo("Neuquen");
  //   List<Hecho> hechosFiltrados = usuario.navegarHechosConFiltros(hechosVarios, filtro);

  //   assertEquals("Incendio en Neuquen", hechosFiltrados.get(0).getTitulo());
  //   assertEquals("Accidente aereo en Neuquen", hechosFiltrados.get(1).getTitulo());
  //   assertEquals(2, hechosFiltrados.size());

  //   filtro.porDescripcion("Accidente");
  //   hechosFiltrados = usuario.navegarHechosConFiltros(hechosVarios, filtro);
  //   assertEquals("Accidente aereo en Neuquen", hechosFiltrados.get(0).getTitulo());
  //   assertEquals(1, hechosFiltrados.size());
  // }

  // @Test
  // public void filtroFechaDelSucesoCorrectamente() {
  //   Coleccion incendios = incendiosForestales();
  //   Visualizador usuario = guest();

  //   Filtro filtro = new Filtro();
  //   filtro.porFechaDelSuceso(LocalDate.of(2020, 1, 1));
  //   List<Hecho> hechosFiltrados = usuario.navegarHechosConFiltros(incendios, filtro);

  //   assertEquals(0, hechosFiltrados.size());

  //   filtro.limpiarFiltros();
  //   filtro.porAnioDelSuceso(2024);
  //   hechosFiltrados = usuario.navegarHechosConFiltros(incendios, filtro);

  //   assertEquals("Incendio forestal Bariloche 2024", hechosFiltrados.get(0).getTitulo());
  //   assertEquals("Incendio forestal Esquel 2024", hechosFiltrados.get(1).getTitulo());
  //   assertEquals(2, hechosFiltrados.size());
  // }

  // @Test
  // public void solicitoyEliminoHechoCorrectamente() {
  //   Administrador admin = adminJuan();
  //   Coleccion incendios = incendiosForestales();
  //   Contribuyente usuario = unContribuyente();
  //   List<Hecho> hechos = usuario.navegarHechos(incendios);
  //   Solicitud sol = usuario.solicitarEliminarHecho(hechos.get(0), "Este hecho es en realidad una Fake News difundida por un extraterrestre de Pluton");

  //   List<Solicitud> solicitudes = new ArrayList<>();
  //   solicitudes.add(sol);
  //   String inputSimulado = "s";
  //   System.setIn(new ByteArrayInputStream(inputSimulado.getBytes()));
  //   admin.responderSolicitud(solicitudes);

  //   assertTrue(hechos.get(0).bloqueado);
  // }

  // private Hecho incendioBariloche() {
  //   return new Hecho(LocalDate.of(2023, 12, 25), new Ubicacion(345,213), "Incendio", "Incendio ocurrido en Bariloche", "Incendio en Bariloche");
  // }

  // private Hecho incendioNeuquen() {
  //   return new Hecho(LocalDate.of(2024, 12, 26), new Ubicacion(365,213), "Incendio", "Incendio ocurrido en Neuquen", "Incendio en Neuquen");
  // }

  // private Hecho accidenteAereo() {
  //   return new Hecho(LocalDate.of(2025, 6, 26), new Ubicacion(315,213), "Accidente Aereo", "Accidente Aereo fatal ocurrido en Neuquen en 2025, avioneta Cessna 172", "Accidente aereo en Neuquen");
  // }

  // private Administrador adminJuan () {
  //   return new Administrador("Juan");
  // }

  // private Coleccion incendiosForestales () {
  //   return new Coleccion("Incendios", "Incendios forestales ocurridos en Argentina", "src/test/resources/fuentePrueba1.cvs");
  // }

  // private Coleccion coleccionVacia () {
  //   return new Coleccion("Hechos Genericos", "Hechos Genericos ocurridos en Argentina", null);
  // }

  // private Visualizador guest() {
  //   return new Visualizador();
  // }

  // private Contribuyente unContribuyente() {
  //   return new Contribuyente("Jose");
  // }

}
