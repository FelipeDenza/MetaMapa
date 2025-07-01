package ar.edu.utn.frba;
import dominio.Informacion.Ubicacion;
import dominio.Informacion.Hecho;
import fuenteDinamica.RepositorioFuenteDinamica;
import fuenteDinamica.FuenteDinamica;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FuenteDinamicaTest {

  // === REQUERIMIENTO 1 - SEGUNDA ENTREGA ===
  @Test
  public void sepuedeCrearunHechoEnFuenteDinamica() {
    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
    FuenteDinamica fuente = new FuenteDinamica(repo);

    Hecho hecho = new Hecho(LocalDate.of(2025, 5, 1), new Ubicacion(123,123), "Cat", "Big cat", "CATT");
    fuente.crearHecho(hecho);

    List<Hecho> hechosDeFuenteDinamica = fuente.leerHechos();

    Assertions.assertEquals(List.of(hecho),hechosDeFuenteDinamica);
  }

}
