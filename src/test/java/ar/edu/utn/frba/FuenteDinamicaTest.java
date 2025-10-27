package ar.edu.utn.frba;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import dominio.Informacion.HechoDinamico;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.Informacion.Hecho;
import dominio.contribuyentePreg.ContribuyenteAnonimo;
import dominio.contribuyentePreg.ContribuyenteIdentificado;
import fuenteDinamica.FuenteDinamica;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FuenteDinamicaTest {

  @Test
  public void testFuenteDinamicaAnonimo() {
    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDateTime.of(2005, 1, 1, 0, 0),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );
    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica");
    LocalDateTime fecha = LocalDateTime.now();
    HechoDinamico hd = fuente.crearHecho(hecho, anonimo, fecha);
    fuente.addHechosDinamicos(hd);


    List<Hecho> hechosDinamicos = fuente.leerHechos();
    assertEquals(1, hechosDinamicos.size());
  }

  @Test
  public void testFuenteDinamica_ContribuyenteAnonimo_NoPuedeEditar() {
    ContribuyenteAnonimo anonimo = new ContribuyenteAnonimo();

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDateTime.of(2005, 1, 1, 0, 0),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );

    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica");
    LocalDateTime fecha = LocalDateTime.now();
    HechoDinamico hd = fuente.crearHecho(hecho, anonimo, fecha);
    fuente.addHechosDinamicos(hd);

    List<HechoDinamico> hechoDinamicos = fuente.leerHechosDinamicos();

    HechoDinamico hechoDinamico = hechoDinamicos.get(0);


    assertThrows(UnsupportedOperationException.class, () ->
        hechoDinamico.editarTitulo("Nuevo título")

    );

  }

  @Test
  public void testFuenteDinamica_ContribuyenteIdentificado_PuedeEditar() {
    ContribuyenteIdentificado identificado = new ContribuyenteIdentificado("Mateo Ramos", 20, 1L);

    Ubicacion ubicacion = new Ubicacion(-27.3627, -55.9008);

    Hecho hecho = new Hecho(
        LocalDateTime.of(2005, 1, 1, 0, 0),
        ubicacion,
        "Incendio forestal",
        "Se detectó un foco de incendio cerca del parque",
        "Incendio en Misiones"
    );

    FuenteDinamica fuente = new FuenteDinamica("fuenteDinamica");
    LocalDateTime fecha = LocalDateTime.now().minusDays(10);
    ;
    HechoDinamico hd = fuente.crearHecho(hecho, identificado, fecha);

    fuente.addHechosDinamicos(hd);

    List<HechoDinamico> hechoDinamicos = fuente.leerHechosDinamicos();

    HechoDinamico hechoDinamico = hechoDinamicos.get(0);


    hechoDinamico.editarTitulo("Nuevo título");
    assertEquals("Nuevo título", hechoDinamico.getTitulo());


  }
//

}
