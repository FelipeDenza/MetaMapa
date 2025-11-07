package repositorios;

import consenso.FiltroConsenso;
import consenso.consensos.Absoluta;
import consenso.consensos.MayoriaSimple;
import consenso.consensos.MultiplesMenciones;

import java.util.Arrays;
import java.util.List;

public class ConsensosDispoinbles {

    private static final List<FiltroConsenso> CONSENSOS = Arrays.asList(
        new Absoluta(),
        new MayoriaSimple(),
        new MultiplesMenciones()
    );

    public static List<FiltroConsenso> todos() {
      return CONSENSOS;
    }

    public static FiltroConsenso porNombre(String nombre) {
      return CONSENSOS.stream()
          .filter(c -> c.getNombre().equalsIgnoreCase(nombre))
          .findFirst()
          .orElse(null);
    }
  }

