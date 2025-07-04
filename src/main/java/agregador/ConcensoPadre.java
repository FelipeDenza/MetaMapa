package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class ConcensoPadre implements Concenso{
  protected Map<String, List<RegistroHechoConcenso>> tablaConcenso = new HashMap<String, List<RegistroHechoConcenso>>();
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
      List<RegistroHechoConcenso> registrosConMismoTitulo = tablaConcenso.get(titulo);

      RegistroHechoConcenso mismoRegistro = registrosConMismoTitulo.stream()
          .filter(r -> r.tieneLosMismosAtributos(hecho))
          .findFirst()
          .orElse(null);

      if (mismoRegistro == null) {
        RegistroHechoConcenso registro = new RegistroHechoConcenso(hecho, fuente);
        registrosConMismoTitulo.add(registro);
      } else {
        mismoRegistro.agregarFuente(fuente);
      }

    } else {
      RegistroHechoConcenso reg = new RegistroHechoConcenso(hecho, fuente);
      tablaConcenso.put(titulo, List.of(reg));
    }
  }

  public void liberarTabla() {
    tablaConcenso.clear();
  }

  public List<Hecho> devolverHechosConcensuados() {
    return tablaConcenso.entrySet().stream()
        .flatMap(entry -> {
          List<RegistroHechoConcenso> lista = entry.getValue();
          int cantidadConIgualTitulo = lista.size();
          return lista.stream()
              .filter(registro -> esConcensuado(registro, cantidadConIgualTitulo))
              .map(RegistroHechoConcenso::getHecho);
        })
        .collect(Collectors.toList());
  }

  protected abstract boolean esConcensuado(RegistroHechoConcenso registro, int cantidadMismoTitulo);
}
