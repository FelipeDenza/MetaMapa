package ar.edu.utn.frba.dds.dominio.Informacion;

import ar.edu.utn.frba.dds.dominio.Criterio.CriterioPertenencia;



import java.util.List;
import java.util.stream.Stream;


public class Coleccion {
  private String handle;

  private String titulo;
  private String descripcion;
  private Fuente fuente;
  private List<CriterioPertenencia> criterios;

  public Coleccion(String handle,String titulo, String descripcion, Fuente fuente,
                   List<CriterioPertenencia> criterios) {
    //revisar
    if (!handle.matches("[a-zA-Z0-9]")) throw new RuntimeException("wrong handle");
    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criterios = criterios;
  }

  private List<Hecho> filtrarPorCriterio(Stream<Hecho> listaHechos){
    return listaHechos.
        filter(h -> criterios.stream().allMatch(c -> c.aplicaA(h))).toList();
  }

  public List<Hecho> obtenerHechos(List<String> bloqueados) {
    return filtrarPorCriterio(fuente.leerHechos().stream().filter(h->bloqueados.contains(h.getTitulo())));
  }

}