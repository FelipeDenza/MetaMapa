package MainEjecutables;

import repositorios.RepositorioFuentes;

public class MainRepositorioFMetaMapa {

  public static void main() {
    RepositorioFuentes repositorio = RepositorioFuentes.getInstance();

    repositorio.getFuentesMetaMapa().forEach(f-> f.actualizarHechos());
  }
}
