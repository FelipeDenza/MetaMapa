package ar.edu.utn.frba.dds;
import java.util.List;
import java.util.stream.Collectors;


public class GestorSolicitudes {

    private List<SolicitudEliminacion> solicitudes;

    public GestorSolicitudes(List<SolicitudEliminacion> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public void agregar(SolicitudEliminacion solicitud) {
        solicitudes.add(solicitud);
    }

    public List<String> obtenerTitulosBloqueados() {
        return solicitudes.stream()
                .filter(SolicitudEliminacion::estaAceptada)
                .map(SolicitudEliminacion::getTituloHecho)
                .collect(Collectors.toList());
    }

    public List<SolicitudEliminacion> getSolicitudes() {
        return solicitudes;
    }
}
