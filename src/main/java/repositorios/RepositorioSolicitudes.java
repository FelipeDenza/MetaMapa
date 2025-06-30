package repositorios;

import dominio.Solicitud.SolicitudEliminacion;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class RepositorioSolicitudes {
    List<SolicitudEliminacion> solicitudes = new ArrayList<SolicitudEliminacion>();

    public void agregar(SolicitudEliminacion solicitud) {
        solicitudes.add(solicitud);
    }

    public List<SolicitudEliminacion> getSolicitudes() {
        return solicitudes;
    }

    public List<String> getTitulosBloqueados() {
        return solicitudes.stream()
            .filter(SolicitudEliminacion::estaAceptada)
            .map(SolicitudEliminacion::getTituloHecho)
            .collect(Collectors.toList());
    }
}
