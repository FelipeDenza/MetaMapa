import dominio.Solicitud.SolicitudEliminacion;
import repositorios.RepositorioSolicitudes;

public class MainGuardadoPrueba {
  public static void main(String[] args) {

    // ESTO FUNCIONA GUARDA LA SOLICITUD EN LA TABLA
    // PARA PROBAR HAY QUE CAMBIAR LAS CONGIGS DE LA DB EN persistence.xml
    RepositorioSolicitudes repo = RepositorioSolicitudes.getInstance();

    SolicitudEliminacion solicitud1 = new SolicitudEliminacion(
        "Muerte en Neuquén, identificador: 13075",
        "Guardado en MySQL",
        null
    );
    solicitud1.aceptar();

    try {
      repo.agregar(solicitud1);
      System.out.println("¡DATO GUARDADO EN MYSQL!");

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
