package repositorios;

import Estadisticas.Estadistica;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import Estadisticas.EstadisticaProvinciaPorColeccion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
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

    // --- MÉTODOS CORREGIDOS PARA TRAER LA ÚLTIMA DE CADA TIPO ---

    public EstadisticaCategoria getUltimaEstadisticaCategoria() {
        return entityManager().createQuery("FROM EstadisticaCategoria e ORDER BY e.fechaInicio DESC", EstadisticaCategoria.class)
                .setMaxResults(1)
                .getResultList()
                .stream().findFirst().orElse(null);
    }

    public List<EstadisticaProvinciaPorColeccion> getUltimasEstadisticasProvinciaPorColeccion() {
        // CORRECCIÓN: Usamos una subquery para traer la estadística con el ID más alto
        // (la última creada) para CADA colección. Así no perdemos ninguna por milisegundos.
        String hql = "SELECT e FROM EstadisticaProvinciaPorColeccion e " +
                "WHERE e.id IN (" +
                "  SELECT MAX(e2.id) FROM EstadisticaProvinciaPorColeccion e2 " +
                "  GROUP BY e2.coleccion" +
                ")";

        return entityManager().createQuery(hql, EstadisticaProvinciaPorColeccion.class)
                .getResultList();
    }

    public List<EstadisticaProvinciaPorCategoria> getUltimasEstadisticasProvinciaPorCategoria() {
        // Misma corrección para Categorías
        String hql = "SELECT e FROM EstadisticaProvinciaPorCategoria e " +
                "WHERE e.id IN (" +
                "  SELECT MAX(e2.id) FROM EstadisticaProvinciaPorCategoria e2 " +
                "  GROUP BY e2.categoria" +
                ")";

        return entityManager().createQuery(hql, EstadisticaProvinciaPorCategoria.class)
                .getResultList();
    }

    public List<EstadisticaHoraPorCategoria> getUltimasEstadisticasHoraPorCategoria() {
        // Misma corrección para Hora por Categoría
        String hql = "SELECT e FROM EstadisticaHoraPorCategoria e " +
                "WHERE e.id IN (" +
                "  SELECT MAX(e2.id) FROM EstadisticaHoraPorCategoria e2 " +
                "  GROUP BY e2.categoria" +
                ")";

        return entityManager().createQuery(hql, EstadisticaHoraPorCategoria.class)
                .getResultList();
    }

    // -----------------------------------------------------------

    public List<String> obtenerCategoriasDisponibles() {
        // Buscamos los nombres únicos. Usamos EstadisticaHoraPorCategoria como referencia,
        // ya que si existe una estadística ahí, la categoría existe.
        String hql = "SELECT DISTINCT e.categoria FROM EstadisticaHoraPorCategoria e ORDER BY e.categoria ASC";

        return entityManager().createQuery(hql, String.class)
                .getResultList();
    }

    public int cantidadSolicitudesSpam() {
        String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
        TypedQuery<Long> query = entityManager().createQuery(jpql, Long.class);
        Long res = query.getSingleResult();
        return res != null ? res.intValue() : 0;
    }
}