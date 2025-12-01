package consenso;
import consenso.consensos.TipoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import repositorios.RepositorioConsensuados;
import repositorios.RepositorioFuente;

public class Consensuador {
  private final Map<String, List<RegistroHechoConsenso>> tablaConsenso = new HashMap<>();
  private int cantidadFuentesTotales;


  public Consensuador() {
    this.cantidadFuentesTotales = 0;
  }

//  public void actualizarHechosConsensuados(List<Fuente> fuentes) {
//    fuentes.forEach(fuente -> agregarFuente(fuente.leerHechos(), fuente));
//
//    List<RegistroHechoConsenso> registros = devolverHechosConsensuados();
//
//    RepositorioConsensuados rh = RepositorioConsensuados.getInstance();
//    rh.actualizarRegistros(registros);
//
//    liberarTabla();
//  }



  public void actualizarHechosConsensuados(List<Fuente> fuentes) {

    RepositorioConsensuados rh = RepositorioConsensuados.getInstance();

    fuentes.forEach(fuente -> {
      agregarFuente(fuente.leerHechos(), fuente);
      RepositorioFuente.getInstance().detach(fuente);
    });

    List<RegistroHechoConsenso> registros = devolverHechosConsensuados();
    rh.actualizarRegistros(registros);

    liberarTabla();
  }

  // ... (agregarFuente y agregarHecho quedan IDÉNTICOS, no cambian nada) ...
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
      List<RegistroHechoConsenso> nuevaLista = new ArrayList<>();
      nuevaLista.add(reg);
      tablaConsenso.put(titulo, nuevaLista);
    }
  }

  private void liberarTabla() {
    tablaConsenso.clear();
    cantidadFuentesTotales = 0;
  }

  // CAMBIO 3: Lógica principal actualizada para usar el Enum
  private List<RegistroHechoConsenso> devolverHechosConsensuados() {
  return tablaConsenso.values().stream()
      .flatMap(List::stream)
      .map(registro -> {
        List<RegistroHechoConsenso> conflictos = tablaConsenso.get(registro.getTitulo());

        // 1. Polimorfismo: Calculamos qué etiquetas se ganó este hecho
        Set<TipoConsenso> cumplidos = Arrays.stream(TipoConsenso.values())
            .filter(estrategia -> estrategia.esConsensuado(registro, conflictos, cantidadFuentesTotales))
            .collect(Collectors.toSet());

        registro.setAlgoritmos(cumplidos);
        return registro;
      })
      // 2. FILTRO CLAVE:
      // Si el hecho no cumplió NINGÚN algoritmo (la lista está vacía),
      // lo descartamos y NO se guarda en la base de datos.
      .filter(registro -> !registro.getAlgoritmos().isEmpty())

      .collect(Collectors.toList());
}

}