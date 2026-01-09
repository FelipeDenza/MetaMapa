package fuenteDinamica.solicitud.estado;

import dominio.Informacion.Hecho;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Solicitud {

  private Hecho hecho;
  private EstadoRevision estado;
  private LocalDateTime fecha;
  private String comentario;
//  private final Contribuyente autor;
  private boolean esAnonimo;
  private List<HistorialEstados> historialEstados;

  public Solicitud(Hecho hecho, boolean esAnonimo, LocalDateTime fecha) {
    this.hecho = hecho;
//    this.autor = autor;
    this.estado = EstadoRevision.PENDIENTE;
    this.fecha = fecha;
    this.esAnonimo = esAnonimo;
  }

  public void cambiarEstado(EstadoRevision nuevoEstado) {
    estado = nuevoEstado;
    // Para llevar registro sobre los cambios de estado
    historialEstados.add(new HistorialEstados(nuevoEstado, LocalDate.now()));
  }

  public void aceptar() {
    cambiarEstado(EstadoRevision.ACEPTADA);
  }

  public void aceptarConCambios(String comentarios) {
    cambiarEstado(EstadoRevision.ACEPTADO_CON_CAMBIOS);
    this.comentario = comentarios;
  }

  public void rechazar(String comentarios) {
    cambiarEstado(EstadoRevision.RECHAZADO);
    this.comentario = comentarios;
  }

  public void editarTitulo(String titulo) {
    if (!puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    hecho.editarTitulo(titulo);

  }

  public void editarDescripcion(String descripcion) {
    if (!puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    hecho.editarTitulo(descripcion);

  }

  public boolean puedeEditar() {
    // Si ya esta aceptada no se puede editar, ya que se deberia revisar devuelta
    //es anonima deberia ser en el futuro el contribuyente y etc
    return !esAnonimo &&
        fecha.plusDays(7).isAfter(LocalDateTime.now()) &&
        (estado == EstadoRevision.PENDIENTE || estado == EstadoRevision.ACEPTADO_CON_CAMBIOS);
  }

  public boolean estaPendiente() {
    return estado == EstadoRevision.PENDIENTE;
  }

  public boolean estaAceptada() {
    return estado == EstadoRevision.ACEPTADA;
  }

  public Hecho getHecho() {
    return hecho;
  }

  public EstadoRevision getEstado() {
    return estado;
  }

  public String getComentario() {
    return comentario;
  }

  public LocalDateTime getFechaCreacion() {
    return fecha;
  }
}
