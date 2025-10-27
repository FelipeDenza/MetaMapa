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
        try {
            entityManager().getTransaction().begin();

            entityManager().persist(solicitud);

            entityManager().getTransaction().commit();

        } catch (Exception e) {

            if (entityManager().getTransaction().isActive()) {
                entityManager().getTransaction().rollback();
            }
            throw e;
        }
    }



    public List<SolicitudEliminacion> getSolicitudesPendientes() {
        String hql = "FROM SolicitudEliminacion s WHERE s.estado = :estado";

        TypedQuery<SolicitudEliminacion> query = entityManager().createQuery(hql, SolicitudEliminacion.class);

        // Aquí le dices que solo traiga las que están PENDIENTE
        query.setParameter("estado", EstadoSolicitud.PENDIENTE); // Asumiendo que tienes un Enum 'EstadoSolicitud'

        return query.getResultList();
    }

    public List<String> getTitulosBloqueados() {
        String hql = "SELECT s.tituloHecho FROM SolicitudEliminacion s WHERE s.estado = :estado";

        TypedQuery<String> query = entityManager().createQuery(hql, String.class);
        query.setParameter("estado", EstadoSolicitud.ACEPTADA);

        // Esto ya devuelve la List<String>, no necesitas stream() ni map()
        return query.getResultList();

    }
}
