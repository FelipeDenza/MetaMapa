package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import repositorios.RepositorioConsensuados;

public class Consensuador {
    private final Map<String, List<RegistroHechoConsenso>> tablaConsenso = new HashMap<String, List<RegistroHechoConsenso>>();
    private int cantidadFuentesTotales;
    private List<FiltroConsenso> algoritmosConcenso;
    private RepositorioConsensuados repositorio;

    public Consensuador(List<FiltroConsenso> algoritmosConcenso, RepositorioConsensuados repositorio) {
      this.algoritmosConcenso = algoritmosConcenso;
      this.cantidadFuentesTotales = 0;
      this.repositorio = repositorio;
    }

  public void actualizarHechosConsensuados(List<Fuente> fuentes) {
    fuentes.forEach( fuente -> { agregarFuente(fuente.leerHechos(), fuente); });
    List<RegistroHechoConsenso> registros = devolverHechosConsensuados();
    repositorio.actualizarRegistros(registros); // Revisar
    liberarTabla();
  }

  private void agregarFuente(List<Hecho> hechos, Fuente fuente) {
      hechos.forEach(hecho -> agregarHecho(hecho, fuente));
      cantidadFuentesTotales++;
    }

  private void agregarHecho(Hecho hecho, Fuente fuente) {
    String titulo = hecho.getTitulo();

    if (tablaConsenso.containsKey(titulo)) {
      List<RegistroHechoConsenso> registrosConMismoTitulo = tablaConsenso.get(titulo);

      RegistroHechoConsenso mismoRegistro = registrosConMismoTitulo.stream()
          .filter(r -> r.tieneLosMismosAtributos(hecho))
          .findFirst()
          .orElse(null);

      if (mismoRegistro == null) {
        RegistroHechoConsenso registro = new RegistroHechoConsenso(hecho, fuente);
        registrosConMismoTitulo.add(registro);
      } else {
        mismoRegistro.agregarFuente(fuente);
      }

    } else {
      RegistroHechoConsenso reg = new RegistroHechoConsenso(hecho, fuente);
      tablaConsenso.put(titulo, List.of(reg));
    }
  }

  private void liberarTabla() {
    tablaConsenso.clear();
    cantidadFuentesTotales = 0;
  }

  private List<RegistroHechoConsenso> devolverHechosConsensuados() {
    return tablaConsenso.values().stream()
        .flatMap(lista -> lista.stream()
            .map(registro -> {
              List<FiltroConsenso> cumplidos = algoritmosConcenso.stream()
                  .filter(a -> a.esConsensuado(registro, lista, cantidadFuentesTotales))
                  .collect(Collectors.toList());

              registro.setAlgoritmos(cumplidos);
              return registro;
            })
            .filter(registro -> !registro.getAlgoritmos().isEmpty()))
        .collect(Collectors.toList());
  }
  private boolean cumpleAlgunConsenso(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros) {
    return algoritmosConcenso.stream().anyMatch(a -> a.esConsensuado(registro, listaRegistros, cantidadFuentesTotales));
  }

  private List<FiltroConsenso> consensosCumplidos(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros) {
      return algoritmosConcenso
          .stream()
          .filter(algoritmoConcenso -> algoritmoConcenso.esConsensuado(registro, listaRegistros, cantidadFuentesTotales))
          .collect(Collectors.toList());
  }
}
