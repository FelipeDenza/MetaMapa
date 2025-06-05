package agregador.dominio.Informacion;

import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;



public class Hecho {

  private String titulo;
  private String descripcion;
  private String categoria;
  private UbicacionDto ubicacion;
  private LocalDate fechaDelSuceso;
  private LocalDate fechaDeCarga; //fecha que se creo el hecho
  private String provenienteDe;

  private String nombreContribuyente;

  public Hecho(LocalDate fecha, UbicacionDto ubicacion,
               String categoria, String descripcion, String titulo) {

    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicacion;
    this.categoria = categoria;
    this.descripcion = descripcion;
    this.titulo = titulo;
  }

  @Override
  public String toString() {
    return "Hecho{" +
        "titulo='" + titulo + '\'' +
        ", descripcion='" + descripcion + '\'' +
        ", categoria='" + categoria + '\'' +
        ", ubicacion=" + ubicacion +
        '}';
  }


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

  public UbicacionDto getUbicacion() {
    return ubicacion;
  }

  public String getCategoria() {
    return categoria;
  }

  public String getDescripcion() {
    return descripcion;
  }

}
