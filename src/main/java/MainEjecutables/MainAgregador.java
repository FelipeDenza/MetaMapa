package MainEjecutables;

import agregador.AgregadorF;

public class MainAgregador {

  public static void main(String[] args) {
    AgregadorF agregador = AgregadorF.getInstancia();

    agregador.meterEnRepositorio();
  }
}
