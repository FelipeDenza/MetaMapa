package dominio.Informacion;

import dominio.Informacion.Ubicacion.Provincias;
import dominio.Informacion.Ubicacion.Ubicacion;
import dominio.contribuyentePreg.Contribuyente;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.*;

@Entity
public class HechoDinamico extends Hecho {

  @Id
  @GeneratedValue
  private Long id;

  @Enumerated(EnumType.STRING)
  EstadoHechoDinamico estado;

  @Column
  private LocalDateTime fechaCreacion;

  @Column
  public String comentario;


  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "autor_id", nullable = true)
  private Contribuyente autor;

  @Enumerated(EnumType.STRING)
  private Provincias provincia;

  @Column
  private String nombreArchivo;


  public HechoDinamico(){}

  public HechoDinamico(
      java.time.LocalDateTime fechaDelSuceso,
      Ubicacion ubicacion,
      String categoria,
      String descripcion,
      String titulo,
      Contribuyente autor,
      LocalDateTime fechaCreacion,
      String nombreArchivo) {

    super(fechaDelSuceso, ubicacion, categoria, descripcion, titulo);
    this.fechaCreacion = fechaCreacion;
    this.estado = EstadoHechoDinamico.AEVALUAR;
    this.autor = autor;
    this.nombreArchivo = nombreArchivo;
  }

  public Long getId() {
    return id;
  }

  public EstadoHechoDinamico getEstado() {
    return estado;
  }

  public void cambiarEstado(EstadoHechoDinamico estado) {
    this.estado = estado;
  }

  public void aceptar() {
    cambiarEstado(EstadoHechoDinamico.ACEPTADO);
  }

  public void rechazar() {
    cambiarEstado(EstadoHechoDinamico.RECHAZADO);
  }

  public void aceptarConCambios(String comentarios) {
    cambiarEstado(EstadoHechoDinamico.AMODIFICAR);
    this.comentario = comentarios;
  }

  public String getNombreArchivo() {
    return nombreArchivo;
  }

  public void rechazar(String comentarios) {
    cambiarEstado(EstadoHechoDinamico.RECHAZADO);
    this.comentario = comentarios;
  }

  @Override
  public void editarTitulo(String titulo) {
    if (puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    super.editarTitulo(titulo);

  }
  @Override
  public void editarDescripcion(String descripcion) {
    if (!puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    super.editarDescripcion(descripcion);

  }
  public boolean puedeEditar() {

    return !autor.puedeEditar() &&
        fechaCreacion.plusDays(7).isAfter(LocalDateTime.now()) &&
        (estado == EstadoHechoDinamico.AEVALUAR || estado == EstadoHechoDinamico.AMODIFICAR);
  }

  public void setComentario(String comentario){
    this.comentario = comentario;
  }

}
