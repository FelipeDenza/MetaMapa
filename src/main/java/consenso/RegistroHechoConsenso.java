package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class RegistroHechoConsenso {
  private final Hecho hecho;
  private final List<Fuente> mismosAtributos = new ArrayList<>();
  private List<FiltroConsenso> algoritmos = new ArrayList<>();

  RegistroHechoConsenso(Hecho hecho, Fuente primeraFuente) {
    this.hecho = hecho;
    mismosAtributos.add(primeraFuente);
  }

  public boolean tieneLosMismosAtributos(Hecho hechoAComparar) {
    return hecho.equals(hechoAComparar);
  }

  public void agregarFuente(Fuente fuente) {
    if(!mismosAtributos.contains(fuente)) {
      mismosAtributos.add(fuente);
    }
  }

  public int cantidadHechosIguales() {
    return mismosAtributos.size();
  }

  public Hecho getHecho() {
    return hecho;
  }

  public List<Fuente> getFuentes() {
    return mismosAtributos;
  }

  public boolean tieneFuenteDistintaA(List<Fuente> fuentesAComparar) {
    return mismosAtributos.stream().anyMatch(f -> !fuentesAComparar.contains(f));
  }


  public List<FiltroConsenso> getAlgoritmos() { return algoritmos; }

  public void setAlgoritmos(List<FiltroConsenso> algoritmos) { this.algoritmos = algoritmos; }
}
