package MainEjecutables;

import Estadisticas.RepositorioEstadisticas;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

public class MainEstadisticas implements WithSimplePersistenceUnit {

  public static void main(String[] args) {
    // Necesitamos crear una instancia para poder usar 'withTransaction'
    MainEstadisticas ejecutable = new MainEstadisticas();
    ejecutable.correrLogica();
  }

  // Creamos un método no-estático
  public void correrLogica() {

    System.out.println("Iniciando conexión y transacción...");

    // ¡ESTA ES LA PARTE VITAL!
    // Sin esto, NADA se guarda en la base de datos.
    withTransaction(() -> {
      RepositorioEstadisticas repo = RepositorioEstadisticas.getInstance();
      repo.actualizarEstadistica();
    });

    System.out.println("¡Estadísticas guardadas! (Commit realizado)");
  }
}

