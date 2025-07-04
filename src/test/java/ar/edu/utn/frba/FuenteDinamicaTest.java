package ar.edu.utn.frba;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion;
import dominio.Informacion.Hecho;
import dominio.contribuyente.ContribuyenteAnonimo;
import dominio.contribuyente.ContribuyenteIdentificado;
import fuenteDinamica.RepositorioFuenteDinamica;
import fuenteDinamica.FuenteDinamica;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FuenteDinamicaTest {

  // === REQUERIMIENTO 1 - SEGUNDA ENTREGA ===
//  @Test
//  public void sepuedeCrearunHechoEnFuenteDinamica() {
//    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
//    FuenteDinamica fuente = new FuenteDinamica(repo);
//
//    Hecho hecho = new Hecho(LocalDate.of(2025, 5, 1), new Ubicacion(123,123), "Cat", "Big cat", "CATT");
//    fuente.crearHecho(hecho);
//
//    List<Hecho> hechosDeFuenteDinamica = fuente.leerHechos();
//
//    Assertions.assertEquals(List.of(hecho),hechosDeFuenteDinamica);
//  }

  @Test
  public void testFuenteDinamicaAnonimo() {
    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDate.of(2005, 1, 1),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );
    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica", repo);
    LocalDateTime fecha  = LocalDateTime.now();
    fuente.crearHecho(hecho, anonimo, fecha);



    List<Hecho> hechosDinamicos = fuente.leerHechos();
    assertEquals(1, hechosDinamicos.size());
  }
  @Test
  public void testFuenteDinamica_ContribuyenteAnonimo_NoPuedeEditar() {
    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDate.of(2005, 1, 1),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );

    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica",repo);
    LocalDateTime fecha  = LocalDateTime.now();
    fuente.crearHecho(hecho, anonimo, fecha);

    List<HechoDinamico> hechoDinamicos = fuente.leerHechosDinamicos();

    HechoDinamico hechoDinamico = hechoDinamicos.get(0);


    assertThrows(UnsupportedOperationException.class, () ->
        hechoDinamico.editarTitulo("Nuevo título")

    );

  }

  @Test
  public void testFuenteDinamica_ContribuyenteIdentificado_PuedeEditar() {
    ContribuyenteIdentificado identificado = new ContribuyenteIdentificado("Mateo Ramos", 20);

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDate.of(2005, 1, 1),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );

    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica",repo);
    LocalDateTime fecha  =LocalDateTime.now().minusDays(10);;
    fuente.crearHecho(hecho, identificado, fecha);


    List<HechoDinamico> hechoDinamicos = fuente.leerHechosDinamicos();

    HechoDinamico hechoDinamico = hechoDinamicos.get(0);


    hechoDinamico.editarTitulo("Nuevo título");
    assertEquals("Nuevo título", hechoDinamico.getHecho().getTitulo());


  }
//

}
