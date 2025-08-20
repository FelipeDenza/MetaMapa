package MainEjecutables;

import fuenteProxy.MetaMapa.RepositorioFuentesMM;

public class MainRepositorioProxy {

  public static void main(String[] args) {
    RepositorioFuentesMM repositorio = RepositorioFuentesMM.getInstancia();

    repositorio.actualizarHechos();
  }
}
