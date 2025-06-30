package dominio.Informacion;

import dominio.Criterio.Criterio;
import java.util.List;
import java.util.stream.Collectors;

public class Coleccion {
  private String handle;
  private String titulo;
  private String descripcion;
  private Fuente fuente;
  private List<Criterio> criteriosPertenencia;

  public Coleccion(String handle, String titulo, String descripcion, Fuente fuente,
                   List<Criterio> criterios) {
    if (criterios == null)  throw new RuntimeException("Sin lista de criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");
    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criteriosPertenencia = criterios;
  }

  public String getHandle() {
    return this.handle;
  }

  public String getTitulo() {
    return this.titulo;
  }

  public String getDescripcion() {
    return this.descripcion;
  }

  private List<Hecho> filtrarPorCriterio(List<Hecho> listaHechos, List<Criterio> criterios) {
    if(criterios.isEmpty()) return listaHechos;

    return listaHechos.stream()
        .filter(h -> criterios.stream().allMatch(c -> c.aplica(h))).toList();
  }

  private List<Hecho> filtrarBloqueados(List<Hecho> listaHechos, List<String> bloqueados) {
    if (bloqueados == null || bloqueados.isEmpty()) return listaHechos;

    return listaHechos.stream()
        .filter(h -> !bloqueados.contains(h.getTitulo()))
        .toList();

  }

  private List<Hecho> hechos() {
    return fuente.leerHechos();
  }

  public List<Hecho> obtenerHechos(List<String> bloqueados) {
    if(bloqueados == null || bloqueados.isEmpty()) {
      return filtrarPorCriterio(hechos(), this.criteriosPertenencia);
    }

    return filtrarBloqueados(filtrarPorCriterio(hechos(), this.criteriosPertenencia), bloqueados);
  }

  public List<Hecho> obtenerHechosConFiltro(List<String> bloqueados, List<Criterio> filtros) {
    return filtrarPorCriterio(this.obtenerHechos(bloqueados), filtros);
  }

}