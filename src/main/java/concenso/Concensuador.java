package concenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import repositorios.RepositorioConsensuados;

public class Concensuador {
    private Map<String, List<RegistroHechoConcenso>> tablaConcenso = new HashMap<String, List<RegistroHechoConcenso>>();
    private int cantidadFuentesTotales;
    private List<AlgoritmoConcenso> algoritmosConcenso;
    private RepositorioConsensuados repositorio;

    public Concensuador(List<AlgoritmoConcenso> algoritmosConcenso, RepositorioConsensuados repositorio) {
      this.algoritmosConcenso = algoritmosConcenso;
      this.cantidadFuentesTotales = 0;
      this.repositorio = repositorio;
    }

  public void actualizarHechosConcensuados(List<Fuente> fuentes) {
    fuentes.forEach( fuente -> { agregarFuente(fuente.leerHechos(), fuente); });
    List<RegistroHechoConcenso> registros = devolverHechosConcensuados();
    repositorio.actualizarRegistros(registros);
    liberarTabla();
  }

  private void agregarFuente(List<Hecho> hechos, Fuente fuente) {
      hechos.forEach(hecho -> agregarHecho(hecho, fuente));
      cantidadFuentesTotales++;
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

  private void liberarTabla() {
    tablaConcenso.clear();
    cantidadFuentesTotales = 0;
  }

  private List<RegistroHechoConcenso> devolverHechosConcensuados() {
    return tablaConcenso.entrySet().stream()
        .flatMap(entry -> {
          List<RegistroHechoConcenso> lista = entry.getValue();
          return lista.stream()
              .filter(registro -> cumpleAlgunConcenso(registro, lista))
              .peek(registro -> registro.setAlgoritmos(concensosCumplidos(registro, lista)));
        })
        .collect(Collectors.toList());
  }

  private boolean cumpleAlgunConcenso(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros) {
    return algoritmosConcenso.stream().anyMatch(a -> a.esConcensuado(registro, listaRegistros, cantidadFuentesTotales));
  }

  private List<AlgoritmoConcenso> concensosCumplidos(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros) {
      return algoritmosConcenso
          .stream()
          .filter(algoritmoConcenso -> algoritmoConcenso.esConcensuado(registro, listaRegistros, cantidadFuentesTotales))
          .collect(Collectors.toList());
  }
}
