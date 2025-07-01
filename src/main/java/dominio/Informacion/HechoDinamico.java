package dominio.Informacion;

import dominio.contribuyente.Contribuyente;
import java.time.LocalDateTime;
import java.util.List;

public class HechoDinamico {
  Hecho hecho;
  EstadoHechoDinamico estado;
  private LocalDateTime fecha;
  private String comentario;
  //  private final Contribuyente autor;
  private Contribuyente contribuyente;
//  private List<HistorialEstados> historialEstados;


  public HechoDinamico(Hecho h,  Contribuyente contribuyente, LocalDateTime fecha){
    this.hecho = h;
    this.estado = EstadoHechoDinamico.AEVALUAR;
    this.fecha = fecha;
    this.contribuyente = contribuyente;
  }

  public Hecho getHecho() {
    return hecho;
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

//  public void modificarHecho(Hecho hecho) {
//    this.hecho = hecho;
//    this.estado = EstadoHechoDinamico.AEVALUAR;
//  }

  public void editarTitulo(String titulo) {
    if (puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    hecho.editarTitulo(titulo);

  }

  public void editarDescripcion(String descripcion) {
    if (!puedeEditar()) {
      throw new UnsupportedOperationException("No se puede editar el solicitud");

    }
    hecho.editarDescripcion(descripcion);

  }


  public boolean puedeEditar() {
    // Si ya esta aceptada no se puede editar, ya que se deberia revisar devuelta
    // es anonima deberia ser en el futuro el contribuyente y etc
    return !contribuyente.puedeEditar() &&
        fecha.plusDays(7).isAfter(LocalDateTime.now()) &&
        (estado == EstadoHechoDinamico.AEVALUAR || estado == EstadoHechoDinamico.AMODIFICAR);
  }

}
