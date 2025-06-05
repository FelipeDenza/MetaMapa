package globalDtos;

import java.time.LocalDate;
import globalDtos.UbicacionDto;


public class HechoDto {

  private String titulo;
  private String descripcion;
  private String categoria;
  private UbicacionDto ubicacion;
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

  public UbicacionDto getUbicacion() {
    return ubicacion;
  }

  public String getCategoria() {
    return categoria;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public HechoDto(LocalDate fecha, UbicacionDto ubicacion,
               String categoria, String descripcion, String titulo) {

    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicacion;
    this.categoria = categoria;
    this.descripcion = descripcion;
    this.titulo = titulo;
  }
  @Override
  public String toString() {
    return "HechoDto{" +
        "fecha=" + fechaDelSuceso +
        ", ubicacion=" + ubicacion +
        ", categoria='" + categoria + '\'' +
        ", descripcion='" + descripcion + '\'' +
        ", titulo='" + titulo + '\'' +
        '}';
  }


}
