import dominio.Usuario;
import repositorios.RepositorioUsuarios;
import javax.persistence.EntityTransaction;

public class MainUsuariosPrueba {
  public static void main(String[] args) {
    RepositorioUsuarios repo = RepositorioUsuarios.getInstance();

//    EntityTransaction tx = repo.entityManager().getTransaction();
//    tx.begin();
//
//    // Crear 3 usuarios de ejemplo
//    Usuario user1 = new Usuario("messi", "000");
//    Usuario user2 = new Usuario("pogba", "123");
//    Usuario user3 = new Usuario("goat",  "111");
//
//    // Guardarlos en la base
//    repo.registrar(user1);
//    repo.registrar(user2);
//    repo.registrar(user3);
//
//    tx.commit();
//
//    System.out.println("Usuarios registrados: " + repo.contar());

    // Prueba de login
    try {
      Usuario encontrado = repo.buscar("messi", "000");
      System.out.println("Login correcto! Usuario: " + encontrado.getNombre());
    } catch (Exception e) {
      System.out.println("Error en login o usuario no encontrado");
    }

    repo.entityManager().close();
  }
}