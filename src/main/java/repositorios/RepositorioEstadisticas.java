package repositorios;

import Estadisticas.Estadistica;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import Estadisticas.EstadisticaProvinciaPorColeccion; // <--- AGREGADO
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.TypedQuery;

public class RepositorioEstadisticas implements WithSimplePersistenceUnit {

    private static RepositorioEstadisticas instance = new RepositorioEstadisticas();

    public static RepositorioEstadisticas getInstance() {
        if (instance == null) {
            instance = new RepositorioEstadisticas();
        }
        return instance;
    }

    public void guardar(Estadistica estadistica) {
        withTransaction(() -> {
            entityManager().persist(estadistica);
        });
    }

    public EstadisticaCategoria getUltimaEstadisticaCategoria() {
        String hql = "FROM EstadisticaCategoria e ORDER BY e.fechaInicio DESC";
        List<EstadisticaCategoria> resultados = entityManager().createQuery(hql, EstadisticaCategoria.class)
                .setMaxResults(1)
                .getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    public List<EstadisticaProvinciaPorCategoria> getUltimasEstadisticasProvinciaPorCategoria() {
        String subQueryHql = "SELECT MAX(e.fechaInicio) FROM EstadisticaProvinciaPorCategoria e";

        // Manejo de null por si la tabla está vacía
        List<LocalDateTime> fechas = entityManager().createQuery(subQueryHql, LocalDateTime.class).getResultList();
        LocalDateTime maxFecha = fechas.isEmpty() ? null : fechas.get(0);

        if (maxFecha == null) {
            return new ArrayList<>();
        }

        String hql = "FROM EstadisticaProvinciaPorCategoria e WHERE e.fechaInicio = :maxFecha";

        return entityManager().createQuery(hql, EstadisticaProvinciaPorCategoria.class)
                .setParameter("maxFecha", maxFecha)
                .getResultList();
    }

    public List<EstadisticaHoraPorCategoria> getUltimasEstadisticasHoraPorCategoria() {
        String subQueryHql = "SELECT MAX(e.fechaInicio) FROM EstadisticaHoraPorCategoria e";

        List<LocalDateTime> fechas = entityManager().createQuery(subQueryHql, LocalDateTime.class).getResultList();
        LocalDateTime maxFecha = fechas.isEmpty() ? null : fechas.get(0);

        if (maxFecha == null) {
            return new ArrayList<>();
        }

        String hql = "FROM EstadisticaHoraPorCategoria e WHERE e.fechaInicio = :maxFecha";

        return entityManager().createQuery(hql, EstadisticaHoraPorCategoria.class)
                .setParameter("maxFecha", maxFecha)
                .getResultList();
    }

    // --- NUEVO MÉTODO AGREGADO PARA QUE FUNCIONE EL CONTROLLER ---
    public List<EstadisticaProvinciaPorColeccion> getUltimasEstadisticasProvinciaPorColeccion() {
        String subQueryHql = "SELECT MAX(e.fechaInicio) FROM EstadisticaProvinciaPorColeccion e";

        List<LocalDateTime> fechas = entityManager().createQuery(subQueryHql, LocalDateTime.class).getResultList();
        LocalDateTime maxFecha = fechas.isEmpty() ? null : fechas.get(0);

        if (maxFecha == null) {
            return new ArrayList<>();
        }

        String hql = "FROM EstadisticaProvinciaPorColeccion e WHERE e.fechaInicio = :maxFecha";

        return entityManager().createQuery(hql, EstadisticaProvinciaPorColeccion.class)
                .setParameter("maxFecha", maxFecha)
                .getResultList();
    }
    // -----------------------------------------------------------

    public int cantidadSolicitudesSpam() {
        String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
        TypedQuery<Long> query = entityManager().createQuery(jpql, Long.class);
        // Manejo seguro si no hay resultados (aunque count suele devolver 0)
        Long res = query.getSingleResult();
        return res != null ? res.intValue() : 0;
    }

    public <T extends Estadistica> T obtenerMasReciente(Class<T> clase) {
        List<T> lista = entityManager().createQuery(
                "SELECT e FROM " + clase.getSimpleName() + " e ORDER BY e.fechaInicio DESC",
                clase
        ).setMaxResults(1).getResultList();

        return lista.isEmpty() ? null : lista.get(0);
    }
}