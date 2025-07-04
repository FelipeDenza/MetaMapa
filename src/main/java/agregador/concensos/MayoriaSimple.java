package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroHechoConcenso;

public class MayoriaSimple extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroHechoConcenso registro, int cantidadMismoTitulo){
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho >= cantidadFuentesTotales/2;
  }
}
