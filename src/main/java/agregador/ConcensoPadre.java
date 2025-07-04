package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class ConcensoPadre implements Concenso{
  protected Map<String, RegistroTablaConcenso> tablaConcenso = new HashMap<String, RegistroTablaConcenso>();
  protected int cantidadFuentesTotales;

  public void setCantidadFuentesTotales(int cantidadFuentesTotales) {
    this.cantidadFuentesTotales = cantidadFuentesTotales;
  }

  public void agregarHechos(List<Hecho> hechos, Fuente fuente) {
    hechos.forEach(hecho -> agregarHecho(hecho, fuente));
  }

  private void agregarHecho(Hecho hecho, Fuente fuente) {
    String titulo = hecho.getTitulo();

    if (tablaConcenso.containsKey(titulo)) {
      RegistroTablaConcenso reg = tablaConcenso.get(titulo);

      reg.agregarMismoTitulo(fuente);
      if(reg.tieneLosMismosAtributos(hecho)) {
        reg.agregarMismoAtributo(fuente);
      }

    } else {
      RegistroTablaConcenso reg = new RegistroTablaConcenso(hecho, fuente);
      tablaConcenso.put(titulo, reg);
    }
  }

  public void liberarTabla() {
    tablaConcenso.clear();
  }

  public List<Hecho> devolverHechosConcensuados() {
    return tablaConcenso.values().stream()
        .filter(this::esConcensuado)
        .map(RegistroTablaConcenso::getHecho)
        .collect(Collectors.toList());
  }

  protected abstract boolean esConcensuado(RegistroTablaConcenso registro);
}
