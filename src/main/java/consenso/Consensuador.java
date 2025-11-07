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
    rh.actualizarRegistros(registros); // Esto ahora guarda las entidades en la DB
    liberarTabla();
  }

  private void agregarFuente(List<Hecho> hechos, Fuente fuente) {
    hechos.forEach(hecho -> agregarHecho(hecho, fuente));
    cantidadFuentesTotales++;
  }

  private void agregarHecho(Hecho hecho, Fuente fuente) {
    String titulo = hecho.getTitulo();

    // Obtiene la lista de registros para este título
    List<RegistroHechoConsenso> registrosConMismoTitulo = tablaConsenso.get(titulo);

    if (registrosConMismoTitulo != null) {
      // El título ya existe, buscamos si los atributos coinciden
      RegistroHechoConsenso mismoRegistro = registrosConMismoTitulo.stream()
          .filter(r -> r.tieneLosMismosAtributos(hecho))
          .findFirst()
          .orElse(null);

      if (mismoRegistro == null) {
        // Mismo título, pero nuevo set de atributos
        RegistroHechoConsenso registro = new RegistroHechoConsenso(hecho, fuente);
        registrosConMismoTitulo.add(registro);
      } else {
        // Mismo título y mismos atributos, solo agregamos la fuente
        mismoRegistro.agregarFuente(fuente);
      }

    } else {
      // --- ¡BUG CORREGIDO! ---
      // Es un título nuevo, creamos una NUEVA LISTA MUTABLE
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
          // Obtiene la lista de registros con el mismo título
          List<RegistroHechoConsenso> grupoDeTitulo = tablaConsenso.get(registro.getHecho().getTitulo());

          // Calcula todos los consensos que este registro cumple
          List<FiltroConsenso> cumplidos = algoritmosConcenso.stream()
              .filter(a -> a.esConsensuado(registro, grupoDeTitulo, cantidadFuentesTotales))
              .collect(Collectors.toList());

          registro.setAlgoritmos(cumplidos); // Asigna los algoritmos cumplidos
          return registro;
        })
        .filter(registro -> !registro.getAlgoritmos().isEmpty()) // Filtra los que cumplieron al menos uno
        .collect(Collectors.toList());
  }

}