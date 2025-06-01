package ar.edu.utn.frba.dds.Informacion;

import ar.edu.utn.frba.dds.criterio.CriterioPertenencia;


import java.util.List;


public class Coleccion {
  private String titulo;
  private String descripcion;
  private Fuente fuente;
  private List<CriterioPertenencia> criterios;

  public Coleccion(String titulo, String descripcion, Fuente fuente, List<CriterioPertenencia> criterios) {
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criterios = criterios;
  }

  public List<Hecho> obtenerHechos(List<String> titulosBloqueados) {
    return fuente.obtenerHechos(criterios, titulosBloqueados);
  }

}