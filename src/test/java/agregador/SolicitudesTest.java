package agregador;

import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import dominio.Solicitud.DetectorDeSpam;
import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import repositorios.RepositorioSolicitudes;
import service.SolicitudService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class SolicitudesTest {

  private DetectorDeSpam detectorDeSpam;

  @BeforeEach
  void initDetectorDeSpam() {
    detectorDeSpam = mock(DetectorDeSpam.class);
  }

  // === REQUERIMIENTO 5 - PRIMERA ENTREGA ===

  @Test
  public void sePuedeCrearSolicitud() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso", null);

    Assertions.assertEquals("Accidente Falta #345", solicitud.getTituloHecho());
    Assertions.assertEquals("Muy falso", solicitud.getMotivo());
    Assertions.assertEquals(EstadoSolicitud.PENDIENTE, solicitud.getEstado());
  }

  @Test
  public void siMotivoEstaVacioUnaExcepcionEsLanzada() {
    Assertions.assertThrows(RuntimeException.class, () -> new SolicitudEliminacion("Ejemplo", "", null));
  }

  // === REQUERIMIENTO 6 - PRIMERA ENTREGA ===
  @Test
  public void sePuedeAceptarSolicitud() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso", null);

    solicitud.aceptar();

    assertTrue(solicitud.estaAceptada());
  }

  @Test
  public void sePuedeRechazarSolicitud() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso", null);

    solicitud.rechazar();

    Assertions.assertEquals(EstadoSolicitud.RECHAZADA, solicitud.getEstado());
  }

  @Test
  public void losHechosBloqueadosNoSeMuestran() {
    RepositorioSolicitudes repositorioSolicitudes = new RepositorioSolicitudes();
    Fuente fuenteMock = new StubFuente();

    SolicitudEliminacion solicitud = new SolicitudEliminacion("Muerte en Neuquén, identificador: 13075", "Muy falso", null);
    solicitud.aceptar();
    repositorioSolicitudes.agregar(solicitud);

    Coleccion coleccion = new Coleccion(
        "w2343242",
        "Colección de prueba",
        "Prueba con bloqueos",
        fuenteMock,
        List.of()
    );

    assertFalse(repositorioSolicitudes.getTitulosBloqueados().isEmpty(), "No se bloqueo ningun hecho");
    assertFalse(
        coleccion.obtenerHechos(repositorioSolicitudes.getTitulosBloqueados()).stream()
            .anyMatch(hecho -> "Muerte en Neuquén, identificador: 13075".equals(hecho.getTitulo())),
        "El hecho bloqueado aún está presente en la colección"
    );
  }

  // === REQUERIMIENTO 4 - SEGUNDA ENTREGA ===
  @Test
  public void seRechazaSolicitudPorSpam() {

    when(detectorDeSpam.esSpam("Muy falso")).thenReturn(true);

    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso", null);

    Assertions.assertEquals(EstadoSolicitud.RECHAZADA, solicitud.getEstado());
  }

  @Test
  public void noSeRechazaSolicitudQueNoEsSpam() {

    when(detectorDeSpam.esSpam(anyString()))
        .thenAnswer(invocacion -> {
          String arg = invocacion.getArgument(0);
          return "Muy falso".equals(arg);
        });

    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Algo falso", detectorDeSpam);

    Assertions.assertEquals(EstadoSolicitud.PENDIENTE, solicitud.getEstado());
  }

  public static class StubFuente implements Fuente {
    @Override
    public List<Hecho> leerHechos() {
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
  }
}



