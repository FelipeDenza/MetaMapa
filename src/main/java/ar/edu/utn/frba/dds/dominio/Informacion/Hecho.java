package ar.edu.utn.frba.dds.dominio.Informacion;

import java.time.LocalDate;



public class Hecho {

  private String titulo;
  private String descripcion;
  private String categoria;
  private Ubicacion ubicacion;
  private LocalDate fechaDelSuceso;
  private LocalDate fechaDeCarga; //fecha que se creo el hecho
  private String provenienteDe;

  private String nombreContribuyente;



  public String getTitulo() {
    return titulo;
  }


  public String getNombreContribuyente() {
    return nombreContribuyente;
  }

  public String getProvenienteDe() {
    return provenienteDe;
  }

  public LocalDate getFechaDeCarga() {
    return fechaDeCarga;
  }

  public LocalDate getFechaDelSuceso() {
    return fechaDelSuceso;
  }

  public Ubicacion getUbicacion() {
    return ubicacion;
  }

  public String getCategoria() {
    return categoria;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public Hecho(LocalDate fecha, Ubicacion ubicacion,
               String categoria, String descripcion, String titulo) {

    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicacion;
    this.categoria = categoria;
    this.descripcion = descripcion;
    this.titulo = titulo;
  }


}
