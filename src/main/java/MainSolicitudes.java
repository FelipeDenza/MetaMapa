
import dominio.Solicitud.SolicitudEliminacion;
import repositorios.RepositorioSolicitudes;

import java.util.List;

public class MainSolicitudes {

  public static void main(String[] args) {

    // Obtener instancia del repositorio
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();

    try {
      // Pedir todas las solicitudes guardadas en la base de datos
      List<SolicitudEliminacion> solicitudes = repoSolicitudes.getSolicitudesPendientes();

      if (solicitudes.isEmpty()) {
        System.out.println("No hay solicitudes registradas en la base de datos.");
      } else {
        System.out.println("--- Solicitudes encontradas (" + solicitudes.size() + ") ---");
        for (SolicitudEliminacion solicitud : solicitudes) {
          System.out.println("Título del hecho: " + solicitud.getTituloHecho());
          System.out.println("Motivo: " + solicitud.getMotivo());
          System.out.println("Estado: " + (solicitud.estaAceptada() ? "ACEPTADA" : "PENDIENTE/RECHAZADA"));
          System.out.println("------------------------------------");
        }
      }

    } catch (Exception e) {
      System.out.println("Ocurrió un error al obtener las solicitudes:");
      e.printStackTrace();
    }
  }
}
