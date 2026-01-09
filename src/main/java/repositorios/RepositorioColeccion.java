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

      entityManager().persist(coleccion);

  }

  public Coleccion buscarPorId(Long id) {

      String jpql = "SELECT c FROM Coleccion c " +
          "LEFT JOIN FETCH c.fuente " + // Trae la fuente
          "LEFT JOIN FETCH c.criteriosPertenencia " + // Trae los criterios
          "WHERE c.id = :id";

      Coleccion coleccion = entityManager()
          .createQuery(jpql, Coleccion.class)
          .setParameter("id", id)
          .getSingleResult();

      return coleccion;


  }

  public List<Coleccion> buscarTodas() {

      String sql = "SELECT * FROM Coleccion";

      Query query = entityManager().createNativeQuery(sql, Coleccion.class);
      return query.getResultList();
  }

  public void actualizar(Coleccion coleccion) {
    withTransaction(() -> {
      entityManager().merge(coleccion);
    });
  }

  public List<Coleccion> buscarPorTitulo(String titulo) {
      return entityManager()
              .createQuery("FROM Coleccion c WHERE LOWER(c.titulo) LIKE LOWER(:nombre)", Coleccion.class)
              .setParameter("nombre", "%" + titulo + "%") // Los % son para que busque parcial (antes y después)
              .getResultList();
    }

}
