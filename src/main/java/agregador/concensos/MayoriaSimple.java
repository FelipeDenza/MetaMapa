package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroTablaConcenso;

public class MayoriaSimple extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroTablaConcenso registro){
    int cantidadSeRepiteElMismoHecho = registro.cantidadFuentesMismoAtributo();

    return cantidadSeRepiteElMismoHecho >= cantidadFuentesTotales/2;
  }
}
