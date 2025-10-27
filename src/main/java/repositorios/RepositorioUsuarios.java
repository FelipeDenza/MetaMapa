package repositorios;

import dominio.Rol;
import dominio.Usuario;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.Optional;
import javax.persistence.NoResultException;
import org.apache.commons.codec.digest.DigestUtils;

public class RepositorioUsuarios implements WithSimplePersistenceUnit {

  private static RepositorioUsuarios instance = new RepositorioUsuarios();

  public RepositorioUsuarios() {}

  public static RepositorioUsuarios getInstance() {
    if (instance == null) {
      instance = new RepositorioUsuarios();
    }
    return instance;
  }

  public Usuario registrar(String nombre, String contrasenia, Rol rol) {
    try {



      entityManager().getTransaction().begin();

      Usuario usuario = new Usuario(nombre, contrasenia, rol);
      entityManager().persist(usuario);

      entityManager().getTransaction().commit();

      return usuario;

    } catch (Exception e) {

      if (entityManager().getTransaction().isActive()) {
        entityManager().getTransaction().rollback();
      }
      throw e;
    }

  }

  public long contar() {
    return entityManager().createQuery("from Usuario").getResultStream().count();
  }

  public Usuario buscar(String nombre, String contrasenia) {

    return entityManager()
        .createQuery("from Usuario where nombre = :nombre and hashPassorwd = :hashPassorwd"
            , Usuario.class)
        .setParameter("nombre", nombre)
        .setParameter("hashPassorwd", DigestUtils.sha256Hex(contrasenia))
        .getResultList()
        .get(0);
  }

  public Optional<Usuario> buscarPorNombre(String nombre) {
    try {
      Usuario usuario = entityManager()
          .createQuery("from Usuario where nombre = :nombre", Usuario.class)
          .setParameter("nombre", nombre)
          .getSingleResult();

      return Optional.of(usuario);

    } catch (NoResultException e) {
      return Optional.empty();
    }
  }

  public Usuario buscarPorID(Long id) {

      Usuario usuario = entityManager()
          .createQuery("from Usuario where id = :id", Usuario.class)
          .setParameter("id",id)
          .getSingleResult();

      return usuario;


  }

}