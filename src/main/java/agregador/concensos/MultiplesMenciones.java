package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroHechoConcenso;
import java.util.List;

public class MultiplesMenciones extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros){
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();
    boolean hayMismoTituloEnOtraFuente = listaRegistros.stream().anyMatch(otroReg -> otroReg.tieneFuenteDistintaA(registro.getFuentes()));

    return cantidadSeRepiteElMismoHecho >= 2
        && !hayMismoTituloEnOtraFuente;
  }
}
