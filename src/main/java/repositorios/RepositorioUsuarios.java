package repositorios;

import dominio.Rol;
import dominio.Usuario;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;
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

  public Usuario registrar(String nombre, String contrasenia, Rol rol, int edad) {
    Usuario usuario = new Usuario(nombre, contrasenia, rol, edad);
    entityManager().persist(usuario);
    return usuario;


  }

  public Usuario buscar(String nombre, String contrasenia) {

    List<Usuario> usuarios = entityManager()
        .createQuery("from Usuario where nombre = :nombre and hashPassorwd = :hashPassorwd", Usuario.class)
        .setParameter("nombre", nombre)
        .setParameter("hashPassorwd", DigestUtils.sha256Hex(contrasenia))
        .getResultList();

    if (usuarios.isEmpty()) {
      return null;
    }

    return usuarios.get(0);
  }

  public Usuario buscarPorNombre(String nombre) {

      List<Usuario> usuarios  = entityManager()
          .createQuery("from Usuario where nombre = :nombre", Usuario.class)
          .setParameter("nombre", nombre)
          .getResultList();

      if (usuarios.isEmpty()) {
        return null;
      }

      return usuarios.get(0);
  }

  public Usuario buscarPorID(Long id) {

      Usuario usuario = entityManager()
          .createQuery("from Usuario where id = :id", Usuario.class)
          .setParameter("id",id)
          .getSingleResult();

      return usuario;


  }

}