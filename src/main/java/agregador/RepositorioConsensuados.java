package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dominio.Dupla;

public class RepositorioConsensuados {
  protected Map<String, List<RegistroHechoConcenso>> tablaConsenso = new HashMap<>();
  private List<Dupla<Hecho, List<Integer>>> hechos = new ArrayList<>();
  protected int cantidadFuentesTotales;

  public void setCantidadFuentesTotales(int cantidadFuentesTotales) {
    this.cantidadFuentesTotales = cantidadFuentesTotales;
  }

  public void generarTablaConsenso(List<Hecho> hechos, Fuente fuente) {
    hechos.forEach(hecho -> agregarHecho(hecho, fuente));
  }


  private void agregarHecho(Hecho hecho, Fuente fuente) {
    String titulo = hecho.getTitulo();

    if (tablaConsenso.containsKey(titulo)) {
      List<RegistroHechoConcenso> registrosConMismoTitulo = tablaConsenso.get(titulo);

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
      tablaConsenso.put(titulo, List.of(reg));
    }
  }

  public void liberarTabla() {
    tablaConsenso.clear();
  }

  public void filtrarHechosConsensuados() {
    Iterator<Map.Entry<String, List<RegistroHechoConcenso>>> it = tablaConsenso.entrySet().iterator();

    while (it.hasNext()) {
      Map.Entry<String, List<RegistroHechoConcenso>> entry = it.next();
      List<RegistroHechoConcenso> valor = entry.getValue();

      it.remove();

      valor.forEach(registro -> {
        if (esConsensuado(registro, valor)) {
          insertarHechoConsensuado(registro.getHecho());
        }
      });
    }
  }

  private boolean esConsensuado(RegistroHechoConcenso reg, List<RegistroHechoConcenso> valor) {
    return true;
  }

  private void insertarHechoConsensuado(Hecho hecho) {

  }

}
