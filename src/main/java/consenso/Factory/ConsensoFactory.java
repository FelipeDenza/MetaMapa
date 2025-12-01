package consenso.Factory;

import consenso.consensos.SinConsenso;
import consenso.consensos.TipoConsenso;
import consenso.consensos.Absoluta;
import consenso.consensos.MayoriaSimple;
import consenso.consensos.MultiplesMenciones;
import consenso.FiltroConsenso;

public class ConsensoFactory {

  public static FiltroConsenso crearConsenso(TipoConsenso tipo) {
    return switch (tipo) {
      case ABSOLUTA -> new Absoluta();
      case MAYORIA_SIMPLE -> new MayoriaSimple();
      case MULTIPLES_MENCIONES -> new MultiplesMenciones();
      default -> throw new IllegalArgumentException("Tipo de consenso no soportado: " + tipo);
    };
  }
}
