package ar.edu.utn.frba.dds;

public class Filtro {
  public String titulo;
  public String descripcion;
  public String categoria;
  public String ubicacion;
  public String fecha;
  public String fechaDeCarga;
  public String origen;
  public String contenidoMultimedia;

  public Filtro(String titulo, String descripcion, String categoría,
                String ubicación, String fecha, String fechaDeCarga,
                String origen, String contenidoMultimedia) {

    this.titulo = titulo;
    this.descripcion = descripcion;
    this.categoria = categoria;
    this.ubicacion = ubicacion;
    this.fecha = fecha;
    this.fechaDeCarga = fechaDeCarga;
    this.origen = origen;
    this.contenidoMultimedia = contenidoMultimedia;
  }
}
