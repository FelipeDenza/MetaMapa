package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroTablaConcenso;

public class Absoluta extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroTablaConcenso registro){
    int cantidadSeRepiteElMismoHecho = registro.cantidadFuentesMismoAtributo();

    return cantidadSeRepiteElMismoHecho == cantidadFuentesTotales;
  }
}
