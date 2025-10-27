package repositorios;

import dominio.Informacion.Coleccion;
import dominio.Informacion.HechoDinamico;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
import java.util.Optional;
import javax.persistence.NoResultException;
import javax.persistence.Query;

public class RepositorioColeccion implements WithSimplePersistenceUnit {
  private static RepositorioColeccion instance;

  private RepositorioColeccion(){}

  public static RepositorioColeccion getInstance() {
    if (instance == null) {
      instance = new RepositorioColeccion();
    }
    return instance;
  }

  public void guardar(Coleccion coleccion) {
    try {
      entityManager().getTransaction().begin();

      entityManager().persist(coleccion);

      entityManager().getTransaction().commit();

    } catch (Exception e) {

      if (entityManager().getTransaction().isActive()) {
        entityManager().getTransaction().rollback();
      }
      throw e;
    }
  }

  public Optional<Coleccion> buscarPorId(Long id) {
    try {
      String jpql = "SELECT c FROM Coleccion c " +
          "LEFT JOIN FETCH c.fuente " + // Trae la fuente
          "LEFT JOIN FETCH c.criteriosPertenencia " + // Trae los criterios
          "WHERE c.id = :id";

      Coleccion coleccion = entityManager()
          .createQuery(jpql, Coleccion.class)
          .setParameter("id", id)
          .getSingleResult();

      return Optional.of(coleccion);

    } catch (NoResultException e) {
      return Optional.empty(); // No se encontró
    }
  }

  public List<Coleccion> buscarTodas() {

      String sql = "SELECT * FROM Coleccion";

      Query query = entityManager().createNativeQuery(sql, Coleccion.class);
      return query.getResultList();


  }

}
