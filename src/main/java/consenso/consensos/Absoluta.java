package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import repositorios.RepositorioConsensuados;
import static consenso.consensos.TipoConsenso.ABSOLUTO;

@Entity
@DiscriminatorValue("ABSOLUTA")
public class Absoluta extends FiltroConsenso {

  public String getNombre() {
    return "Absoluta"; // Corregido "Abosoluta"
  }

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    // El hecho debe estar en TODAS las fuentes
    return registro.cantidadHechosIguales() == fuentesTotales;
  }
}