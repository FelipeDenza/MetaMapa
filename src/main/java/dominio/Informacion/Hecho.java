package dominio.Informacion;

import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Hecho {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private String titulo;

  @Column
  private String descripcion;

  @Column
  private String provenienteDe;

  @Column
  private String nombreContribuyente;

  @Column
  private String categoria;

  @Column
  private LocalDateTime fechaDelSuceso;

  @Column
  private LocalDateTime fechaDeCarga; //fecha que se creo el hecho

  @Embedded
  private Ubicacion ubicacion;

  protected Hecho() {}

  public Hecho(LocalDateTime fecha, Ubicacion ubicacion,
               String categoria, String descripcion, String titulo) {

    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicacion;
    this.categoria = categoria;
    this.descripcion = descripcion;
    this.titulo = titulo;
  }

  private String normalizar(String texto) {
    if (texto == null) return null;
    return texto.chars()
        .mapToObj(c -> (c >= 32 && c <= 126 && "áéíóúÁÉÍÓÚñÑüÜ".indexOf(c) == -1) ? String.valueOf((char)c) : "x")
        .collect(Collectors.joining());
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

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || this.getClass() != o.getClass()) return false;
    Hecho hecho = (Hecho) o;

    return normalizar(titulo).equals(normalizar(hecho.titulo)) &&
        normalizar(descripcion).equals(normalizar(hecho.descripcion)) &&
        normalizar(categoria).equals(normalizar(hecho.categoria));
  }

  @Override
  public int hashCode() {
    return Objects.hash(normalizar(titulo), normalizar(descripcion), normalizar(categoria));
  }

  public void editarTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void editarDescripcion(String descripcion) {
    this.descripcion = descripcion;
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

  public LocalDateTime getFechaDeCarga() {
    return fechaDeCarga;
  }

  public LocalDateTime getFechaDelSuceso() {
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

}
