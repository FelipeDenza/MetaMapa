package concenso.concensos;

import concenso.RegistroHechoConcenso;
import concenso.AlgoritmoConcenso;
import java.util.List;

public class Absoluta implements AlgoritmoConcenso {

  @Override
  public boolean esConcensuado(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho == fuentesTotales;
  }

}
