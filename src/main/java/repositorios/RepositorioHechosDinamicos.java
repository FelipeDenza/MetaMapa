package repositorios;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
import java.util.function.Consumer;
import javax.persistence.CacheRetrieveMode;
import javax.persistence.CacheStoreMode;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

public class RepositorioHechosDinamicos implements WithSimplePersistenceUnit {
  private static RepositorioHechosDinamicos instance;

  public RepositorioHechosDinamicos() {}

  public static RepositorioHechosDinamicos getInstance() {
    if (instance == null) {
      instance = new RepositorioHechosDinamicos();
    }
    return instance;
  }

  public void guardar(HechoDinamico hechoDinamico) {

    entityManager().persist(hechoDinamico);

  }

  public List<HechoDinamico> buscarPorTexto(String busquedaUsuario) {
    // Usamos websearch_to_tsquery que es "inteligente" para procesar lo que escribe el humano
    String sql = "SELECT * FROM HechoDinamico " +
        "WHERE (coalesce(titulo, '') || ' ' || coalesce(descripcion, '')) ILIKE :termino " +
        "AND estado = :estado";

    // 2. Pasamos ambos parámetros
    return entityManager().createNativeQuery(sql, HechoDinamico.class)
        .setParameter("termino", "%" + busquedaUsuario + "%") // Los % son para la búsqueda parcial
        .setParameter("estado", EstadoHechoDinamico.ACEPTADO.name()) // Pasamos el ENUM como String
        .getResultList();
  }

  public HechoDinamico buscarPorTitulo(String titulo) {

    // 1. Usamos una consulta SQL exacta, no un MATCH
    String sql = "SELECT * FROM HechoDinamico " +
        "WHERE titulo = :titulo " +
        "AND estado = :estado";

    Query query = entityManager().createNativeQuery(sql, HechoDinamico.class)
        .setParameter("estado", EstadoHechoDinamico.ACEPTADO.name())
        .setParameter("titulo", titulo); //

    try {

      return (HechoDinamico) query.getSingleResult();

    } catch (NoResultException e) {
      return null;
    }
  }

  public void bloquearHecho(String titulo){

  }

  public List<HechoDinamico> buscarTodos() {
    String hql = "FROM HechoDinamico h WHERE h.estado = :estado";

    Query query = entityManager().createQuery(hql, HechoDinamico.class)
  .setParameter("estado", EstadoHechoDinamico.ACEPTADO);
    return query.getResultList();
  }

  public List<Hecho> buscarTodosParaColeccion() {
    String hql = "FROM HechoDinamico h WHERE h.estado = :estado";

    Query query = entityManager().createQuery(hql, Hecho.class)
        .setParameter("estado", EstadoHechoDinamico.ACEPTADO);
    return query.getResultList();
  }
  public List<HechoDinamico> buscarPorUsuario(Long id) {

    String hql = "FROM HechoDinamico h " +
        "LEFT JOIN FETCH h.autor " +
        "WHERE h.autor.usuario.id = :id";

    return entityManager().createQuery(hql, HechoDinamico.class)
        .setParameter("id", id)
        .setHint("javax.persistence.cache.retrieveMode", CacheRetrieveMode.BYPASS)
        .setHint("javax.persistence.cache.storeMode", CacheStoreMode.REFRESH)
        .getResultList();
  }




  public void cambiarEstadoHecho(HechoDinamico hecho) {


    entityManager().merge(hecho);
  }
  public List<HechoDinamico> buscarPendientesConAutor() {
    String hql = "FROM HechoDinamico h LEFT JOIN FETCH h.autor " +
        "WHERE h.estado = :estado";

    return entityManager().createQuery(hql, HechoDinamico.class)
        .setParameter("estado", EstadoHechoDinamico.AEVALUAR)
        .setHint("javax.persistence.cache.retrieveMode", CacheRetrieveMode.BYPASS)
        .getResultList();
  }

  public HechoDinamico buscarPorId(Long id) {
    return entityManager().find(HechoDinamico.class, id);
  }


  public List<HechoDinamico> ultimos(int cantidad) {
    return entityManager()
        .createQuery("SELECT h FROM HechoDinamico h ORDER BY h.fechaCreacion DESC", HechoDinamico.class)
        .setMaxResults(cantidad)
        .getResultList();
  }

  public void borrar(HechoDinamico hecho) {
    entityManager().remove(
        entityManager().contains(hecho) ? hecho : entityManager().merge(hecho)
    );
  }

  public void editarHecho(Consumer<EntityManager> work) {
    EntityManager em = entityManager();

    try {
      em.getTransaction().begin();
      work.accept(em);
      em.getTransaction().commit();

    } catch (Exception e) {
      em.getTransaction().rollback();
      throw e;
    }
  }


}
