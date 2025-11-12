package consenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import repositorios.RepositorioConsensuados;

public class Consensuador {
  private final Map<String, List<RegistroHechoConsenso>> tablaConsenso = new HashMap<>();
  private int cantidadFuentesTotales;
  private List<FiltroConsenso> algoritmosConcenso;


  public Consensuador(List<FiltroConsenso> algoritmosConcenso) {
    this.algoritmosConcenso = algoritmosConcenso;
    this.cantidadFuentesTotales = 0;
  }

  public void actualizarHechosConsensuados(List<Fuente> fuentes) {
    fuentes.forEach(fuente -> agregarFuente(fuente.leerHechos(), fuente));
    List<RegistroHechoConsenso> registros = devolverHechosConsensuados();
     RepositorioConsensuados rh = RepositorioConsensuados.getInstance();

    rh.actualizarRegistros(registros);
    liberarTabla();
  }

  private void agregarFuente(List<Hecho> hechos, Fuente fuente) {
    hechos.forEach(hecho -> agregarHecho(hecho, fuente));
    cantidadFuentesTotales++;
  }

  private void agregarHecho(Hecho hecho, Fuente fuente) {
    String titulo = hecho.getTitulo();
    List<RegistroHechoConsenso> registrosConMismoTitulo = tablaConsenso.get(titulo);

    if (registrosConMismoTitulo != null) {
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
      List<RegistroHechoConsenso> nuevaLista = new ArrayList<>(); // No usar List.of()
      nuevaLista.add(reg);
      tablaConsenso.put(titulo, nuevaLista);
    }
  }

  private void liberarTabla() {
    tablaConsenso.clear();
    cantidadFuentesTotales = 0;
  }


  private List<RegistroHechoConsenso> devolverHechosConsensuados() {
    return tablaConsenso.values().stream() // Stream<List<RegistroHechoConsenso>>
        .flatMap(lista -> lista.stream()) // Stream<RegistroHechoConsenso> (todos)
        .map(registro -> {
          List<RegistroHechoConsenso> grupoDeTitulo = tablaConsenso.get(registro.getTitulo());

          List<FiltroConsenso> cumplidos = algoritmosConcenso.stream()
              .filter(a -> a.esConsensuado(registro, grupoDeTitulo, cantidadFuentesTotales))
              .collect(Collectors.toList());

          registro.setAlgoritmos(cumplidos);
          return registro;
        })
        .filter(registro -> !registro.getAlgoritmos().isEmpty())
        .collect(Collectors.toList());
  }

}