package MainEjecutables;

import repositorios.RepositorioFuentes;

public class MainRepositorioMetaMapa {

  public static void main() {
    RepositorioFuentes repositorio = RepositorioFuentes.getInstance();

    repositorio.getRepoMetaMapa().forEach(f-> f.actualizarHechos());
  }
}
