package ar.edu.utn.frba.dds.Informacion;

import java.time.LocalDate;



public class Hecho {
private String titulo;
    private String descripcion;
    private String categoria;
    private double latitud;
    private double longitud;
    private LocalDate fechaHecho;
    private LocalDate fechaCarga;
    private String origen; 
    
    public Hecho(String titulo, String descripcion, String categoria,
                 double latitud, double longitud, LocalDate fechaHecho, String origen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaHecho = fechaHecho;
        this.fechaCarga = LocalDate.now();
        this.origen = origen;
    }

  public String getTitulo() {
    return titulo;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public String getCategoria() {
    return categoria;
  }

  public LocalDate getFechaHecho() {
    return fechaHecho;
  }
}
