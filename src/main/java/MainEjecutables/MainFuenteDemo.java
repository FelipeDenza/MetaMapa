package MainEjecutables;

import repositorios.RepositorioFuentes;

public class MainFuenteDemo {
  public static void main(String[] args) {
    RepositorioFuentes repositorio = RepositorioFuentes.getInstance();

    repositorio.getRepoDemo().forEach(f-> f.actualizarHechos());
  }
}
