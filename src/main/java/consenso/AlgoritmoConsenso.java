package consenso;

import java.util.List;

public interface AlgoritmoConsenso {
  boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales);
}
