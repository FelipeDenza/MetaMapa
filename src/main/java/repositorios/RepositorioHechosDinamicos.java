package repositorios;

import dominio.Informacion.HechoDinamico;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
import javax.persistence.Query;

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
    try {
      entityManager().getTransaction().begin();

      entityManager().persist(hechoDinamico);

      entityManager().getTransaction().commit();

    } catch (Exception e) {

      if (entityManager().getTransaction().isActive()) {
        entityManager().getTransaction().rollback();
      }
      throw e;
    }
  }

  public List<HechoDinamico> buscarPorTexto(String textoBusqueda) {

    String termino = textoBusqueda + "*";


    String sql = "SELECT * FROM hechodinamico " +
        "WHERE MATCH(titulo, descripcion) " +
        "AGAINST (:termino IN BOOLEAN MODE)";

    Query query = entityManager().createNativeQuery(sql, HechoDinamico.class);

    query.setParameter("termino", termino);

    return query.getResultList();
  }

  public List<HechoDinamico> buscarTodos() {
    String sql = "SELECT * FROM hechodinamico";
    Query query = entityManager().createNativeQuery(sql, HechoDinamico.class);
    return query.getResultList();
  }

  public HechoDinamico buscarPorId(Long id) {
    return entityManager().find(HechoDinamico.class, id);
  }

}
