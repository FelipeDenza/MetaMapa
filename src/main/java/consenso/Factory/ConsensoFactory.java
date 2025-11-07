package consenso.Factory;

import consenso.consensos.TipoConsenso;
import consenso.consensos.Absoluta;
import consenso.consensos.MayoriaSimple;
import consenso.consensos.MultiplesMenciones;
import consenso.FiltroConsenso;

public class ConsensoFactory {

  public static FiltroConsenso crearConsenso(TipoConsenso tipo) {
    switch (tipo) {
      case ABSOLUTO:
        return new Absoluta();
      case MAYORIA_SIMPLE:
        return new MayoriaSimple();
      case MULTIPLES_MENCIONES:
        return new MultiplesMenciones();
      default:
        throw new IllegalArgumentException("Tipo de consenso no soportado: " + tipo);
    }
  }
}
