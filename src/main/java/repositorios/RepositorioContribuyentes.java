package repositorios;

import dominio.Usuario;
import dominio.contribuyentePreg.Contribuyente;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
import javax.persistence.TypedQuery;

public class RepositorioContribuyentes implements WithSimplePersistenceUnit {
  private static RepositorioContribuyentes instance = new RepositorioContribuyentes();

  public RepositorioContribuyentes() {}

  public static RepositorioContribuyentes getInstance() {
    if (instance == null) {
      instance = new RepositorioContribuyentes();
    }
    return instance;
  }

  public void registrar(Contribuyente contribuyente) {
    try {



      entityManager().getTransaction().begin();

      entityManager().persist(contribuyente);

      entityManager().getTransaction().commit();

    } catch (Exception e) {

      if (entityManager().getTransaction().isActive()) {
        entityManager().getTransaction().rollback();
      }
      throw e;
    }

  }

  public Contribuyente buscarPorID(Long id) {

    try {

      TypedQuery<Contribuyente> query = entityManager()
          .createQuery(
              "FROM ContribuyenteIdentificado c WHERE id_autor = :id_autor",
              Contribuyente.class
          );

      query.setParameter("id_autor", id);

      List<Contribuyente> resultados = query.getResultList();

      if (resultados.isEmpty()) {
        return null;
      } else {
        return resultados.get(0);
      }

    } catch (Exception e) {

      e.printStackTrace();
      return null;
    }


  }
}
