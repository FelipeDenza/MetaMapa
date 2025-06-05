package ar.edu.utn.frba;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import fuenteDinamica.repositorio.RepositorioFuenteDinamica;
import fuenteDinamica.service.FuenteDinamicaService;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FuenteDinamicaTest {

  // === REQUERIMIENTO 1 - SEGUNDA ENTREGA ===
  @Test
  public void sepuedeCrearunHechoEnFuenteDinamica() {
    RepositorioFuenteDinamica repo = new RepositorioFuenteDinamica();
    FuenteDinamicaService fuente = new FuenteDinamicaService(repo);

    HechoDto hecho = new HechoDto(LocalDate.of(2025, 5, 1), new UbicacionDto(123,123), "Cat", "Big cat", "CATT");
    fuente.crearHecho(hecho);

    List<HechoDto> hechosDeFuenteDinamica = fuente.obtenerHechos();

    Assertions.assertEquals(List.of(hecho),hechosDeFuenteDinamica);
  }
}
