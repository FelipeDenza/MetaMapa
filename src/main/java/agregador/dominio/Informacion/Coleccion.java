package agregador.dominio.Informacion;

import agregador.dominio.Criterio.CriterioPertenencia;


import java.util.List;
import java.util.stream.Stream;


public class Coleccion {
  private String handle;

  private String titulo;
  private String descripcion;
  private Fuente fuente;
  private List<CriterioPertenencia> criterios;

  public Coleccion(String handle, String titulo, String descripcion, Fuente fuente,
                   List<CriterioPertenencia> criterios) {
    if (criterios == null || criterios.isEmpty())  throw new RuntimeException("Sin criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");
    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criterios = criterios;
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

  private List<Hecho> filtrarPorCriterio(List<Hecho> listaHechos) {
    return listaHechos.stream()
        .filter(h -> criterios.stream().allMatch(c -> c.aplicaA(h))).toList();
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
    return filtrarBloqueados(filtrarPorCriterio(hechos()), bloqueados);
  }

}