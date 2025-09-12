package repositorios;

import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.util.List;
import java.util.stream.Collectors;

public class RepositorioSolicitudes implements WithSimplePersistenceUnit {
    private static RepositorioSolicitudes instance;

    private RepositorioSolicitudes() {}

    public static RepositorioSolicitudes getInstance() {
        if (instance == null) {
            instance = new RepositorioSolicitudes();
        }
        return instance;
    }

    public void agregar(SolicitudEliminacion solicitud) {
        entityManager().persist(solicitud);
    }

    public List<SolicitudEliminacion> getSolicitudes() {
        return entityManager()
            .createQuery("from SolicitudEliminacion", SolicitudEliminacion.class)
            .getResultList();
    }

    public List<String> getTitulosBloqueados() {
        return entityManager()
            .createQuery("from SolicitudEliminacion", SolicitudEliminacion.class)
            .getResultList()
            .stream()
            .filter(SolicitudEliminacion::estaAceptada)
            .map(SolicitudEliminacion::getTituloHecho)
            .collect(Collectors.toList());
    }
}
