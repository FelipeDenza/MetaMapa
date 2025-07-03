package dominio.Informacion;

import dominio.Criterio.Criterio;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import repositorios.RepositorioSolicitudes;

public class Coleccion {
  private String handle;
  private String titulo;
  private String descripcion;
  private Fuente fuente;
  private List<Criterio> criteriosPertenencia;
  private RepositorioSolicitudes hechosBloqueados;


  public Coleccion(String handle, String titulo, String descripcion, Fuente fuente,
                   List<Criterio> criterios, RepositorioSolicitudes hechosBloqueados) {
    if (criterios == null)  throw new RuntimeException("Sin lista de criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");

    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criteriosPertenencia = criterios;
    this.hechosBloqueados = hechosBloqueados;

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
    listaHechos.stream().sorted(Comparator.comparing(Hecho::getTitulo));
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
    return filtrarPorCriterio(fuente.leerHechos(), criteriosPertenencia);
  }

  public List<Hecho> obtenerHechos() {
    if(hechosBloqueados == null) return hechos();

    List<String> bloqueados = hechosBloqueados.getTitulosBloqueados();
    return filtrarBloqueados(hechos(), bloqueados);
  }

  public List<Hecho> obtenerHechosConFiltro(List<Criterio> filtros) {
    return filtrarPorCriterio(this.obtenerHechos(), filtros);
  }

}