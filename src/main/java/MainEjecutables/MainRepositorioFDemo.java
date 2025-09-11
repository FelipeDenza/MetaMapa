package MainEjecutables;

import repositorios.RepositorioFuentes;

public class MainRepositorioFDemo {
  public static void main(String[] args) {
    RepositorioFuentes repositorio = RepositorioFuentes.getInstance();

    repositorio.getFuentesDemo().forEach(f-> f.actualizarHechos());
  }
}
