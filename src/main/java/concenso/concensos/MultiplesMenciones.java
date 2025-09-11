package concenso.concensos;

import concenso.AlgoritmoConcenso;
import concenso.RegistroHechoConcenso;
import java.util.List;

public class MultiplesMenciones implements AlgoritmoConcenso {

  @Override
  public boolean esConcensuado(concenso.RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();
    boolean hayMismoTituloEnOtraFuente = listaRegistros.stream().anyMatch(otroReg -> otroReg.tieneFuenteDistintaA(registro.getFuentes()));

    return cantidadSeRepiteElMismoHecho >= 2
        && !hayMismoTituloEnOtraFuente;
  }
}
