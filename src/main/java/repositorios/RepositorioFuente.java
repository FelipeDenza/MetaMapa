package repositorios;

import dominio.Informacion.Fuente;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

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



}
