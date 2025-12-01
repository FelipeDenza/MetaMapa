package repositorios;

import dominio.Informacion.Fuente;
import dominio.Solicitud.SolicitudEliminacion;
import fuenteProxy.demo.FuenteDemo;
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
withTransaction(() ->{

  entityManager().persist(fuente);
});

  }
  public void detach(Object entidad) {
    // No hace falta abrir transacción para esto, solo acceder al EM
    entityManager().detach(entidad);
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

  public List<Fuente> getFuentesNoAgregadoras() {

    String hql = "SELECT f FROM Fuente f " +
        "WHERE f.class != AgregadorF";

    return entityManager()
        .createQuery(hql, Fuente.class)
        .getResultList();
  }


  public List<FuenteDemo> getAllFuentesDemo() {

    String hql = "FROM FuenteDemo";

    return entityManager().createQuery(hql, FuenteDemo.class).getResultList();
  }


}
