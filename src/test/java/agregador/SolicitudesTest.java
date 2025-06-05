package agregador;

import agregador.dominio.Solicitud.DetectorDeSpam;
import agregador.dominio.Solicitud.EstadoSolicitud;
import agregador.dominio.Solicitud.SolicitudEliminacion;

import agregador.service.SolicitudService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso");

    Assertions.assertEquals("Accidente Falta #345", solicitud.getTituloHecho());
    Assertions.assertEquals("Muy falso", solicitud.getMotivo());
    Assertions.assertEquals(EstadoSolicitud.PENDIENTE, solicitud.getEstado());
  }

  @Test
  public void siMotivoEstaVacioUnaExcepcionEsLanzada() {
    Assertions.assertThrows(RuntimeException.class, () -> new SolicitudEliminacion("Ejemplo", ""));
  }

  // === REQUERIMIENTO 6 - PRIMERA ENTREGA ===
  @Test
  public void sePuedeAceptarSolicitud() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso");

    solicitud.aceptar();

    Assertions.assertTrue(solicitud.estaAceptada());
  }

  @Test
  public void sePuedeRechazarSolicitud() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso");

    solicitud.rechazar();

    Assertions.assertEquals(EstadoSolicitud.RECHAZADA, solicitud.getEstado());
  }

  // === REQUERIMIENTO 4 - SEGUNDA ENTREGA ===
  @Test
  public void seRechazaSolicitudPorSpam() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Muy falso");
    SolicitudService service = new SolicitudService(null,  detectorDeSpam);

    when(detectorDeSpam.esSpam("Muy falso")).thenReturn(true);

    service.eliminarSpam(solicitud);

    Assertions.assertEquals(EstadoSolicitud.RECHAZADA, solicitud.getEstado());
  }

  @Test
  public void noSeRechazaSolicitudQueNoEsSpam() {
    SolicitudEliminacion solicitud = new SolicitudEliminacion("Accidente Falta #345", "Algo falso");
    SolicitudService service = new SolicitudService(null, detectorDeSpam);

    when(detectorDeSpam.esSpam(anyString()))
        .thenAnswer(invocacion -> {
          String arg = invocacion.getArgument(0);
          return "Muy falso".equals(arg);
        });

    service.eliminarSpam(solicitud);

    Assertions.assertEquals(EstadoSolicitud.PENDIENTE, solicitud.getEstado());
  }
}
