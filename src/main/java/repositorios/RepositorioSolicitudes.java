package repositorios;

import dominio.Solicitud.EstadoSolicitud;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.util.List;
import java.util.stream.Collectors;
import javax.persistence.TypedQuery;

public class RepositorioSolicitudes implements WithSimplePersistenceUnit {
    private static RepositorioSolicitudes instance;

    public RepositorioSolicitudes() {}

    public static RepositorioSolicitudes getInstance() {
        if (instance == null) {
            instance = new RepositorioSolicitudes();
        }
        return instance;
    }

    public void agregar(SolicitudEliminacion solicitud) {
        entityManager().persist(solicitud);
    }

    public List<SolicitudEliminacion> getSolicitudesPendientes() {
        String hql = "FROM SolicitudEliminacion s WHERE s.estado = :estado";

        TypedQuery<SolicitudEliminacion> query = entityManager().createQuery(hql, SolicitudEliminacion.class);

        query.setParameter("estado", EstadoSolicitud.PENDIENTE);

        return query.getResultList();
    }

    public List<String> getTitulosBloqueados() {
        String hql = "SELECT s.tituloHecho FROM SolicitudEliminacion s WHERE s.estado = :estado";

        TypedQuery<String> query = entityManager().createQuery(hql, String.class);
        query.setParameter("estado", EstadoSolicitud.ACEPTADA);

        return query.getResultList();

    }


    public void eliminar(String titulo) {
        SolicitudEliminacion solicitud = entityManager().find(SolicitudEliminacion.class, titulo);
        if (solicitud != null) {
            entityManager().remove(solicitud);
        }
    }

    public SolicitudEliminacion buscarPorTitulo(String titulo) {
        String hql = "FROM SolicitudEliminacion s WHERE s.tituloHecho = :titulo";
        List<SolicitudEliminacion> resultados = entityManager()
            .createQuery(hql, SolicitudEliminacion.class)
            .setParameter("titulo", titulo)
            .getResultList();

        if (resultados.isEmpty()) {
            return null; // no se encontró ninguna
        } else {
            return resultados.get(0); // devuelve la primera coincidencia
        }
    }



}
