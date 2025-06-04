package agregador.repositorio;

import agregador.dominio.Solicitud.SolicitudEliminacion;
import java.util.ArrayList;
import java.util.List;


public class RepositorioSolicitudes {
    List<SolicitudEliminacion> solicitudes = new ArrayList<SolicitudEliminacion>();

    public void agregar(SolicitudEliminacion solicitud) {
        solicitudes.add(solicitud);
    }

    public List<SolicitudEliminacion> getSolicitudes() {
        return solicitudes;
    }
}
