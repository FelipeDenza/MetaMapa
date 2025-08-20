package dominio.Informacion;

import dominio.contribuyentePreg.Contribuyente;
import java.time.LocalDateTime;

public class HechoDinamico extends Hecho{
  EstadoHechoDinamico estado;
  private LocalDateTime fecha;
  private String comentario;
  //PREGUNTAR VVV
  private Contribuyente autor;
  private String nombreContribuyente;

  public HechoDinamico(
      java.time.LocalDate fechaDelSuceso,
      Ubicacion ubicacion,
      String categoria,
      String descripcion,
      String titulo,
      Contribuyente autor,
      LocalDateTime fecha) {

    super(fechaDelSuceso, ubicacion, categoria, descripcion, titulo);
    this.estado = EstadoHechoDinamico.AEVALUAR;
    this.fecha = fecha;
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
        fecha.plusDays(7).isAfter(LocalDateTime.now()) &&
        (estado == EstadoHechoDinamico.AEVALUAR || estado == EstadoHechoDinamico.AMODIFICAR);
  }

}
