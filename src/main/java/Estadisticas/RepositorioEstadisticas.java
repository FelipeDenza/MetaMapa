package Estadisticas;

import dominio.Informacion.Ubicacion.Provincias;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;;


public class RepositorioEstadisticas {



  @PersistenceContext
  private EntityManager em;

  public void actualizarEstadistica() {
    em.persist(this.provinciaConMasHechos());
    em.persist(this.categoriaConMasHechos());
    em.persist(this.horaConMasHechosDeCategoria());
    em.persist(this.provinciaConMasHechosDeCategoria());
    em.persist(this.cantidadSolicitudesSpam());
  }

//  public void AgregarAgregador(AgregadorF fuente){
//    em().persist(fuente);
//  }

//  INSERT INTO ProviniciaPorCategoria(coleccion_id,provincia,cantidad,calculado_en)
//  SELECT h.coleccion_id, h.provincia, COUNT(*), NOW() FROM hecho h
//  GROUP BY h.coleccion_id, h.provincia

  // 1. Provincia con más hechos por coleccion
  public EstadisticaProvinciaPorColeccion provinciaConMasHechos() {
    String jpql =

        "SELECT h.provincia  " +
            "FROM HechoDinamico h " +
            "GROUP BY h.provincia " +
            "ORDER BY COUNT(h) DESC";
//    (provincia||categoria)
    //chubut || incedios

    Provincias query =
        em.createQuery(jpql, Provincias.class)
            .setMaxResults(1).getSingleResult();

    return new EstadisticaProvinciaPorColeccion(LocalDateTime.now(),  query);
  }

  // 2. Categoría con más hechos
  public Estadistica categoriaConMasHechos() {

    String jpql =
        "SELECT h.categoria, COUNT(h) " +
        "FROM HechoDinamico h " +
        "GROUP BY h.categoria " +
        "ORDER BY COUNT(h) DESC";

    String query =
        em.createQuery(jpql, String.class).setMaxResults(1).getSingleResult();


    return new EstadisticaCategoria(query, LocalDateTime.now());
  }

  // 3. Provincia con más hechos de cierta categoría
  public ProviniciaPorCategoria provinciaConMasHechosDeCategoria() {
    String jpql =
        "SELECT h.provincia, h.categoria, COUNT(h) " +
            "FROM HechoDinamico h " +
            "WHERE h.categoria = :categoria " +
            "GROUP BY h.provincia, h.categoria " +
            "ORDER BY COUNT(h) DESC";

    Provincias query = em.createQuery(jpql, Provincias.class).setMaxResults(1).getSingleResult();

    return new ProviniciaPorCategoria(LocalDate.now(), query);
  }

  // 4. Hora del día con más hechos de cierta categoría
  public EstadisticaHoraConMasHechos horaConMasHechosDeCategoria() {
    String jpql = "SELECT h.fechaDelSuceso " +
        "FROM HechoDinamico h " +
        "WHERE h.categoria = :categoria " +
        "GROUP BY FUNCTION('HOUR', h.fechaDelSuceso) " +
        "ORDER BY COUNT(h) DESC";

    LocalDateTime query = em.createQuery(jpql, LocalDateTime.class).setMaxResults(1).getSingleResult();
    return new EstadisticaHoraConMasHechos(query,LocalDateTime.now());
  }


  // 5. Solicitudes de eliminación spam
  public int cantidadSolicitudesSpam() {
    String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
    TypedQuery<Long> query = em.createQuery(jpql, Long.class);
    return query.getSingleResult().intValue();
  }

  //Obtiene las estadisticas mas recientes
  public <T extends Estadistica> T obtenerMasReciente(Class<T> clase) {
    List<T> lista = em.createQuery(
        "SELECT e FROM " + clase.getSimpleName() + " e ORDER BY e.fechaInicio DESC",
        clase
    ).setMaxResults(1).getResultList();

    return lista.isEmpty() ? null : lista.get(0);
  }

}
