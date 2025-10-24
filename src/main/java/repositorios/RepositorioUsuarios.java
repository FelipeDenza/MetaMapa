package repositorios;

import dominio.Usuario;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import org.apache.commons.codec.digest.DigestUtils;

public class RepositorioUsuarios implements WithSimplePersistenceUnit {

  public static RepositorioUsuarios INSTANCE = new RepositorioUsuarios();

  public void registrar(Usuario usuario) {
    entityManager().persist(usuario);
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

}