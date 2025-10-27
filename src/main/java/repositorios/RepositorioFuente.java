package repositorios;

import dominio.Informacion.Fuente;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;

public class RepositorioFuente implements WithSimplePersistenceUnit  {
  private static RepositorioFuente instance;

  private RepositorioFuente(){}

  public static RepositorioFuente getInstance() {
    if (instance == null) {
      instance = new RepositorioFuente();
    }
    return instance;
  }

  public void guardar(Fuente fuente) {
    try {
      entityManager().getTransaction().begin();

      entityManager().persist(fuente);

      entityManager().getTransaction().commit();

    } catch (Exception e) {

      if (entityManager().getTransaction().isActive()) {
        entityManager().getTransaction().rollback();
      }
      throw e;
    }
  }

  public Fuente findById(Long id) {
    return entityManager()
        .createQuery("from Fuente where id =: id", Fuente.class)
        .setParameter("id", id)
        .getSingleResult();
  }

  public List<Fuente> getAllFuentes() {
    return entityManager()
        .createQuery("from Fuente", Fuente.class)
        .getResultList();
  }




}
