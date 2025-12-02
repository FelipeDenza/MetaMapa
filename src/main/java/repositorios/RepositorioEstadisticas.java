package repositorios;

import Estadisticas.Estadistica;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.TypedQuery;

// 1. Asegúrate de que la clase implementa WithSimplePersistenceUnit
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

    String hql = "FROM EstadisticaCategoria e " +
        "ORDER BY e.fechaInicio DESC";

    List<EstadisticaCategoria> resultados = entityManager().createQuery(hql, EstadisticaCategoria.class)
        .setMaxResults(1)
        .getResultList();

    return resultados.isEmpty() ? null : resultados.get(0);
  }


  public List<EstadisticaProvinciaPorCategoria> getUltimasEstadisticasProvinciaPorCategoria() {

    String subQueryHql = "SELECT MAX(e.fechaInicio) FROM EstadisticaProvinciaPorCategoria e";

    LocalDateTime maxFecha = entityManager().createQuery(subQueryHql, LocalDateTime.class)
        .getSingleResult();

    if (maxFecha == null) {
      return new ArrayList<>();
    }

    String hql = "FROM EstadisticaProvinciaPorCategoria e " +
        "WHERE e.fechaInicio = :maxFecha";



    return entityManager().createQuery(hql, EstadisticaProvinciaPorCategoria.class)
        .setParameter("maxFecha", maxFecha)
        .getResultList();
  }


  public List<EstadisticaHoraPorCategoria> getUltimasEstadisticasHoraPorCategoria() {

    String subQueryHql = "SELECT MAX(e.fechaInicio) FROM EstadisticaHoraPorCategoria e";

    LocalDateTime maxFecha = entityManager().createQuery(subQueryHql, LocalDateTime.class)
        .getSingleResult();

    if (maxFecha == null) {
      return new ArrayList<>();
    }

    String hql = "FROM EstadisticaHoraPorCategoria e " +
        "WHERE e.fechaInicio = :maxFecha";

    return entityManager().createQuery(hql, EstadisticaHoraPorCategoria.class)
        .setParameter("maxFecha", maxFecha)
        .getResultList();
  }

  public int cantidadSolicitudesSpam() {
    String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
    TypedQuery<Long> query = entityManager().createQuery(jpql, Long.class);
    return query.getSingleResult().intValue();
  }

  public <T extends Estadistica> T obtenerMasReciente(Class<T> clase) {
    List<T> lista = entityManager().createQuery(
        "SELECT e FROM " + clase.getSimpleName() + " e ORDER BY e.fechaInicio DESC",
        clase
    ).setMaxResults(1).getResultList();

    return lista.isEmpty() ? null : lista.get(0);
  }

}