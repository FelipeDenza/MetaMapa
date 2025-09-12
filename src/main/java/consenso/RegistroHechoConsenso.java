package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class RegistroHechoConsenso {
  private final Hecho hecho;
  private final List<Fuente> mismosAtributos = new ArrayList<>();
  private List<AlgoritmoConsenso> algoritmos = new ArrayList<>();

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


  public List<AlgoritmoConsenso> getAlgoritmos() { return algoritmos; }

  public void setAlgoritmos(List<AlgoritmoConsenso> algoritmos) { this.algoritmos = algoritmos; }
}
