package agregador.concensos;

import agregador.ConcensoPadre;
import agregador.RegistroTablaConcenso;

public class MultiplesMenciones extends ConcensoPadre {

  @Override
  protected boolean esConcensuado(RegistroTablaConcenso registro){
    int cantidadSeRepiteElMismoHecho = registro.cantidadFuentesMismoAtributo();

    return cantidadSeRepiteElMismoHecho >= 2
        && cantidadSeRepiteElMismoHecho == registro.cantidadFuentesMismoTitulo();
  }
}
