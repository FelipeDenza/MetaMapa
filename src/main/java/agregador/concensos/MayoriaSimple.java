package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroHechoConcenso;
import java.util.List;

public class MayoriaSimple extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros){
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho >= cantidadFuentesTotales/2;
  }
}
