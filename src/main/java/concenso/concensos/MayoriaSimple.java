package concenso.concensos;

import concenso.AlgoritmoConcenso;
import concenso.RegistroHechoConcenso;
import java.util.List;

public class MayoriaSimple implements AlgoritmoConcenso {

  @Override
  public boolean esConcensuado(concenso.RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho >= fuentesTotales/2;
  }
}
