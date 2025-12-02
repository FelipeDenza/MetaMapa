package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import java.util.List;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("SIN_CONSENSO")
public class SinConsenso   extends FiltroConsenso {
  public String getNombre() {
    return "Sin Consenso";
  }

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    return true;
  }
}
