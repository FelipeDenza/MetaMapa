package dominio.Informacion;

import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.persistence.*;

@MappedSuperclass
public class Hecho {

  @Column
  private String titulo;
  @Column
  private String descripcion;
  @Column
  private String categoria;
  @Column
  private LocalDateTime fechaDelSuceso;
  @Column
  private LocalDateTime fechaDeCarga; //fecha que se creó el hecho
  @Column
  private Ubicacion ubicacion;
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  protected Hecho() {
  }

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
        .mapToObj(c -> (c >= 32 && c <= 126 && "áéíóúÁÉÍÓÚñÑüÜ".indexOf(c) == -1) ? String.valueOf((char) c) : "x")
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

  public void setId(Long id) {
    this.id = id;
  }

  public Long getId() {
    return id;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public void setUbicacion(Ubicacion ubicacion) {
    this.ubicacion = ubicacion;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }

  public void setFecha(LocalDateTime fechaDelSuceso) {
    this.fechaDelSuceso = fechaDelSuceso;
  }

  public LocalDateTime getFecha(){return fechaDelSuceso;}

  public void setProvincia(String provincia) {this.ubicacion.setProvincia(provincia);}

  public String getProvincia() {
    return ubicacion.getProvincia();
  }
}
