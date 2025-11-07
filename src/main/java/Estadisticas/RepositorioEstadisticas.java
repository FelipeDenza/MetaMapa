package Estadisticas;

import dominio.Informacion.Ubicacion.Provincias;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.TypedQuery;

// 1. Asegúrate de que la clase implementa WithSimplePersistenceUnit
public class RepositorioEstadisticas implements WithSimplePersistenceUnit {

  // ... (tu código de Singleton se queda igual) ...
  private static RepositorioEstadisticas instance = new RepositorioEstadisticas();
  public static RepositorioEstadisticas getInstance() {
    if (instance == null) {
      instance = new RepositorioEstadisticas();
    }
    return instance;
  }

  // Dejamos este método como lo tenías, para tu 'main()'
  public void actualizarEstadistica() {
    // (Recuerda que estas clases deben ser @Entity y estar en persistence.xml)
    entityManager().persist(this.provinciaConMasHechos());
    entityManager().persist(this.categoriaConMasHechos());
    entityManager().persist(this.horaConMasHechosDeCategoria());
    entityManager().persist(this.provinciaConMasHechosDeCategoria());
  }


  // --- MÉTODOS PARA EL CONTROLADOR (Corregidos para no fallar) ---

  // 1. Provincia con más hechos (Corregido)
  public EstadisticaProvinciaPorColeccion provinciaConMasHechos() {
    String jpql = "SELECT h.provincia FROM HechoDinamico h WHERE h.estado <> 'RECHAZADO' GROUP BY h.provincia ORDER BY COUNT(h) DESC";

    // Usamos getResultList() para evitar el error NoResultException
    List<Provincias> resultados = entityManager().createQuery(jpql, Provincias.class)
        .setMaxResults(1)
        .getResultList();

    if (!resultados.isEmpty()) {
      // Si hay resultados, devolvemos el primero
      return new EstadisticaProvinciaPorColeccion(LocalDateTime.now(), resultados.get(0));
    }
    // Si no hay resultados (tabla vacía), devolvemos null
    return null;
  }

  // 2. Categoría con más hechos (Corregido)
  public EstadisticaCategoria categoriaConMasHechos() {
    String jpql = "SELECT h.categoria FROM HechoDinamico h WHERE h.estado <> 'RECHAZADO' GROUP BY h.categoria ORDER BY COUNT(h) DESC";

    List<String> resultados = entityManager().createQuery(jpql, String.class)
        .setMaxResults(1)
        .getResultList(); // Usamos getResultList()

    if (!resultados.isEmpty()) {
      return new EstadisticaCategoria(resultados.get(0), LocalDateTime.now());
    }
    return null;
  }

  // 3. Provincia con más hechos de cierta categoría (Corregido)
  public ProviniciaPorCategoria provinciaConMasHechosDeCategoria() {
    String jpql = "SELECT h.provincia, h.categoria, COUNT(h) FROM HechoDinamico h WHERE h.estado <> 'RECHAZADO' GROUP BY h.provincia, h.categoria ORDER BY COUNT(h) DESC";

    List<Object[]> resultados = entityManager().createQuery(jpql)
        .setMaxResults(1)
        .getResultList(); // Usamos getResultList()

    if (!resultados.isEmpty()) {
      Object[] resultado = resultados.get(0);
      Provincias provinciaGanadora = (Provincias) resultado[0];
      String categoriaGanadora     = (String) resultado[1];
      int cantidad                 = ((Long) resultado[2]).intValue();

      return new ProviniciaPorCategoria(LocalDateTime.now(), provinciaGanadora, categoriaGanadora, cantidad);
    }
    return null;
  }

  // 4. Hora del día con más hechos de categoría (Corregido)
  public EstadisticaHoraConMasHechos horaConMasHechosDeCategoria() {
    String jpql = "SELECT MAX(h.fechaDelSuceso) FROM HechoDinamico h WHERE h.estado <> 'RECHAZADO' GROUP BY FUNCTION('HOUR', h.fechaDelSuceso), h.categoria ORDER BY COUNT(h) DESC";

    List<LocalDateTime> resultados = entityManager().createQuery(jpql, LocalDateTime.class)
        .setMaxResults(1)
        .getResultList(); // Usamos getResultList()

    if (!resultados.isEmpty()) {
      return new EstadisticaHoraConMasHechos(resultados.get(0), LocalDateTime.now());
    }
    return null;
  }

  // 5. Solicitudes de eliminación spam (Este ya era seguro)
  public int cantidadSolicitudesSpam() {
    String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
    TypedQuery<Long> query = entityManager().createQuery(jpql, Long.class);
    // COUNT siempre devuelve un valor (0 o más), así que getSingleResult() es seguro aquí.
    return query.getSingleResult().intValue();
  }

  // 6. Obtiene las estadisticas mas recientes (Corregido)
  // (Este método estaba fuera de la clase en tu código)
  public <T extends Estadistica> T obtenerMasReciente(Class<T> clase) {
    List<T> lista = entityManager().createQuery(
        "SELECT e FROM " + clase.getSimpleName() + " e ORDER BY e.fechaInicio DESC",
        clase
    ).setMaxResults(1).getResultList();

    return lista.isEmpty() ? null : lista.get(0);
  }

}