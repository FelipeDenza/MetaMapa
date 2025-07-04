package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class RegistroHechoConcenso {
  private final Hecho hecho;
  private final List<Fuente> mismosAtributos = new ArrayList<>();

  RegistroHechoConcenso(Hecho hecho, Fuente primeraFuente) {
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
}
