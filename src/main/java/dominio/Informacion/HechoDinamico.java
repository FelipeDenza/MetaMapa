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
import javax.persistence.ManyToOne;

@Entity
public class HechoDinamico extends Hecho {

  @Id
  @GeneratedValue
  private Long id;

  @Enumerated(EnumType.STRING)
  EstadoHechoDinamico estado;

  @Column
  private String categoria;

  @Column
  private LocalDateTime fechaDelSuceso;

  @Column
  private String comentario;

  @Column
  private String nombreContribuyente;

  @ManyToOne
  private Contribuyente autor;

  @Enumerated(EnumType.STRING)
  private Provincias provincia;
  


  public HechoDinamico(){}

  public HechoDinamico(
      java.time.LocalDateTime fechaDelSuceso,
      Ubicacion ubicacion,
      String categoria,
      String descripcion,
      String titulo,
      Contribuyente autor,
      LocalDateTime fecha) {

    super(fechaDelSuceso, ubicacion, categoria, descripcion, titulo);
    this.estado = EstadoHechoDinamico.AEVALUAR;
    this.fechaDelSuceso = fecha;
    this.autor = autor;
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

  public void aceptarConCambios(String comentarios) {
    cambiarEstado(EstadoHechoDinamico.AMODIFICAR);
    this.comentario = comentarios;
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
        fechaDelSuceso.plusDays(7).isAfter(LocalDateTime.now()) &&
        (estado == EstadoHechoDinamico.AEVALUAR || estado == EstadoHechoDinamico.AMODIFICAR);
  }


}
