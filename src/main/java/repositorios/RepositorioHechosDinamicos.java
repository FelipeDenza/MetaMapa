package repositorios;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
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

  public List<HechoDinamico> buscarPorTexto(String textoBusqueda) {

    String termino = textoBusqueda + "*";


    String sql = "SELECT * FROM HechoDinamico " +
        "WHERE  MATCH(titulo, descripcion) " +
        "AGAINST (:termino IN BOOLEAN MODE)" +
               "and estado = :estado";

    Query query = entityManager().createNativeQuery(sql, HechoDinamico.class)
            .setParameter("estado", EstadoHechoDinamico.ACEPTADO.name());

    query.setParameter("termino", termino);


    return query.getResultList();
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


    String hql = "FROM HechoDinamico h WHERE h.autor.usuario.id = :id";

    Query query = entityManager().createQuery(hql, HechoDinamico.class);

    query.setParameter("id", id);

    return query.getResultList();

  }


  public void cambiarEstadoHecho(HechoDinamico hecho) {


    entityManager().merge(hecho);
  }
  public List<HechoDinamico> buscarPendientesConAutor() {
    String hql = "FROM HechoDinamico h LEFT JOIN FETCH h.autor " +
        "WHERE h.estado = :estado";

    return entityManager().createQuery(hql, HechoDinamico.class)
        .setParameter("estado", EstadoHechoDinamico.AEVALUAR)
        .getResultList();
  }

  public HechoDinamico buscarPorId(Long id) {
    return entityManager().find(HechoDinamico.class, id);
  }

}
