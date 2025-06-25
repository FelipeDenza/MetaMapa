package ar.edu.utn.frba;

import fuenteEstatica.FuenteEstatica;
import fuenteEstatica.adaptador.AdaptadorCsv;
import fuenteEstatica.adaptador.AdaptadorDesastresNaturales;
import fuenteEstatica.adaptador.AdaptadorMuertesViales;
import fuenteEstatica.adaptador.AdaptarStandard;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FuenteEstaticaTest {

  // === REQUERIMIENTO 2 - PRIMERA ENTREGA ===
  @Test
  public void sePuedeImportarArchivoFormatoStandard() {
    AdaptadorCsv adaptadorCsv = new AdaptarStandard();
    FuenteEstatica fuente = new FuenteEstatica("src/test/resources/fuentePrueba1.cvs", adaptadorCsv);

    List<Hecho> hechosArchivo = fuente.leerHechos();
    List<Hecho> hechosPreCargados = primerosHechosStandard();

    IntStream.range(0, Math.min(hechosPreCargados.size(), hechosArchivo.size()))
        .forEach(i -> Assertions.assertTrue(esElMismoHecho(hechosPreCargados.get(i), hechosArchivo.get(i))));
  }

  @Test
  public void sePuedeImportarArchivoDesastresNaturales() {
    AdaptadorCsv adaptadorCsv = new AdaptadorDesastresNaturales();
    FuenteEstatica fuente = new FuenteEstatica("src/test/resources/desastres_naturales.csv", adaptadorCsv);

    List<Hecho> hechosArchivo = fuente.leerHechos();
    List<Hecho> hechosPreCargados = primerosHechosValidosDesastresNaturales();

    IntStream.range(0, Math.min(hechosPreCargados.size(), hechosArchivo.size()))
        .forEach(i -> Assertions.assertTrue(esElMismoHecho(hechosPreCargados.get(i), hechosArchivo.get(i))));
  }

  @Test
  public void sePuedenImportarArchivoMuertesViales() {
    AdaptadorCsv adaptadorCsv = new AdaptadorMuertesViales();
    FuenteEstatica fuente = new FuenteEstatica("src/test/resources/muertes_viales.csv", adaptadorCsv);

    List<Hecho> hechosArchivo = fuente.leerHechos();
    List<Hecho> hechosPreCargados = primerosHechosValidosMuertesViales();

    IntStream.range(0, Math.min(hechosPreCargados.size(), hechosArchivo.size()))
        .forEach(i -> Assertions.assertTrue(esElMismoHecho(hechosPreCargados.get(i), hechosArchivo.get(i))));

  }

  private boolean esElMismoHecho(Hecho h1, Hecho h2) {
    return Objects.equals(h1.getCategoria(), h2.getCategoria())
        && Objects.equals(h1.getDescripcion(), h2.getDescripcion())
        && Objects.equals(h1.getTitulo(), h2.getTitulo());
  }

  private List<Hecho> primerosHechosStandard() {
    List<Hecho> hechos = new ArrayList<>();
    hechos.add(new Hecho(LocalDate.of(2024, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
    hechos.add(new Hecho(LocalDate.of(2023, 6, 15), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
    hechos.add(new Hecho(LocalDate.of(2022, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
    hechos.add(new Hecho(LocalDate.of(2024, 8, 25), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
    hechos.add(new Hecho(LocalDate.of(2020, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 10 muertos y 100 hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2020"));
    hechos.add(new Hecho(LocalDate.of(2010, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 200 muertos y 200 hectareas afectadas. Ocurrido en El Bolson.", "Incendio forestal El Bolson 2010"));
    return hechos;
  }

  private List<Hecho> primerosHechosValidosMuertesViales() {
    List<Hecho> hechos = new ArrayList<>();
    hechos.add(new Hecho(LocalDate.of(2017, 1, 5), new Ubicacion(-68.0, -39.0), "Colisión vehículo-vehículo", "Persona involucrada: Imputado idRegistro 13483", "Muerte en Neuquén, identificador: 13075"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 5), new Ubicacion(-68.0, -39.0), "Colisión vehículo-vehículo", "Persona involucrada: Víctima idRegistro 16629", "Muerte en Neuquén, identificador: 13075"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 27), new Ubicacion(-68.0, -39.0), "Colisión vehículo-vehículo", "Persona involucrada: Imputado idRegistro 13484", "Muerte en Neuquén, identificador: 13076"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 27), new Ubicacion(-68.0, -39.0), "Colisión vehículo-vehículo", "Persona involucrada: Imputado idRegistro 13485", "Muerte en Neuquén, identificador: 13076"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 27), new Ubicacion(-68.0, -39.0), "Colisión vehículo-vehículo", "Persona involucrada: Víctima idRegistro 16630", "Muerte en Neuquén, identificador: 13076"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 20), new Ubicacion(-69.0, -39.0), "Vuelco-Despistes", "Persona involucrada: Imputado idRegistro 13486", "Muerte en Neuquén, identificador: 13077"));
    hechos.add(new Hecho(LocalDate.of(2017, 1, 20), new Ubicacion(-69.0, -39.0), "Vuelco-Despistes", "Persona involucrada: Víctima idRegistro 16631", "Muerte en Neuquén, identificador: 13077"));
    return hechos;
  }

  private List<Hecho> primerosHechosValidosDesastresNaturales() {
    List<Hecho> hechos = new ArrayList<>();
    hechos.add(new Hecho(LocalDate.of(2001, 6, 1), new Ubicacion(0, 0), "Drought", "Ubicación: Ali Sabieh, Dikhil, Djibouti, Obock, Tadjourah provinces, Subtipo: Drought, Muertes: ", "Desastre en Djibouti - Drought"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 1), new Ubicacion(0, 0), "Drought", "Ubicación: Northern Darfur, Northern Kordofan, Red Sea provinces, Subtipo: Drought, Muertes: ", "Desastre en Sudan - Drought"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 1), new Ubicacion(0, 0), "Drought", "Ubicación: Ceel Barde, Rab Dhuure, Tayeeglow, Xudur districts (Bakool province), Garbahaarey, Baardheere districts (Gedo province), Bay, Hiraan provinces, Subtipo: Drought, Muertes: 21", "Desastre en Somalia - Drought"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 26), new Ubicacion(0, 0), "Road", "Ubicación: Calulo, Subtipo: Road, Muertes: 14", "Desastre en Angola - Road"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 8), new Ubicacion(0, 0), "Flood", "Ubicación: Dombre Grande village (Baia Farta district, Benguela province), Massangano village (Cambambe district, Kuanza Norte province), Subtipo: Riverine flood, Muertes: 31", "Desastre en Angola - Flood"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 1), new Ubicacion(0, 0), "Extreme temperature", "Ubicación: Barisal, Chittagong, Dhaka, Khulna, Rajshahi, Rangpur, Sylhet provinces, Subtipo: Cold wave, Muertes: 49", "Desastre en Bangladesh - Extreme temperature"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 12), new Ubicacion(0, 0), "Road", "Ubicación: Pouso Redondo (Etat de Santa Catarina), Subtipo: Road, Muertes: 42", "Desastre en Brazil - Road"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 1), new Ubicacion(0, 0), "Road", "Ubicación: Fujian, Subtipo: Road, Muertes: 22", "Desastre en China - Road"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 9), new Ubicacion(0, 0), "Fire (Miscellaneous)", "Ubicación: Xiangtan (Hunan Province), Subtipo: Fire (Miscellaneous), Muertes: 12", "Desastre en China - Fire (Miscellaneous)"));
    hechos.add(new Hecho(LocalDate.of(2000, 1, 13), new Ubicacion(0, 0), "Road", "Ubicación: Al-Ayyat, Subtipo: Road, Muertes: 21", "Desastre en Egypt - Road"));
    return hechos;
  }


}
