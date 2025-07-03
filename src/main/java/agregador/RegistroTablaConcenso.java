package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class RegistroTablaConcenso {
  private final Hecho hecho;
  private final List<Fuente> mismoTitulo = new ArrayList<Fuente>();;
  private final List<Fuente> mismosAtributos = new ArrayList<Fuente>();;

  RegistroTablaConcenso(Hecho hecho, Fuente primeraFuente) {
    this.hecho = hecho;
    mismoTitulo.add(primeraFuente);
    mismosAtributos.add(primeraFuente);
  }

  public boolean tieneLosMismosAtributos(Hecho hecho_a_comparar) {
    return hecho.equals(hecho_a_comparar);
  }

  public void agregarMismoTitulo(Fuente fuente) {
    if(!mismoTitulo.contains(fuente)) {
      mismoTitulo.add(fuente);
    }
  }

  public void agregarMismoAtributo(Fuente fuente) {
    if(!mismosAtributos.contains(fuente)) {
      mismosAtributos.add(fuente);
    }
  }

  public int cantidadFuentesMismoTitulo() {
    return mismoTitulo.size();
  }

  public int cantidadFuentesMismoAtributo() {
    return mismosAtributos.size();
  }

  public Hecho getHecho() {
    return hecho;
  }
}
