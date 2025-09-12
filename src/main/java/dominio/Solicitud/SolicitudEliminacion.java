package dominio.Solicitud;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class SolicitudEliminacion {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private String tituloHecho;

  @Column
  private String motivo;

  @Column
  private boolean esSpam= false;

  @Enumerated(EnumType.STRING)
  private EstadoSolicitud estado;

  public SolicitudEliminacion() {this.esSpam = true;}

  public void esSpam(){}

  public SolicitudEliminacion(String tituloHecho, String motivo, DetectorDeSpam detectorDeSpam) {
        this.tituloHecho = tituloHecho;
        this.motivo = motivo;

        if(motivo.isEmpty() || tituloHecho.isEmpty()){
            throw new RuntimeException("El titulo ni Motivo no puede ser vacio");
        }

        /*
        if(motivo.length() < 500) {
            throw new RuntimeException("El motivo debe contener al menos 500 caracteres");
        }
        */

        if(detectorDeSpam != null && detectorDeSpam.esSpam(motivo)) {
            this.rechazar();
        } else {
            this.estado = EstadoSolicitud.PENDIENTE;
        }
    }

    public void aceptar() {
        this.estado = EstadoSolicitud.ACEPTADA;
    }

    public void rechazar() {
        this.estado = EstadoSolicitud.RECHAZADA;
    }

    public boolean estaAceptada() {
        return estado == EstadoSolicitud.ACEPTADA;
    }

    public EstadoSolicitud getEstado() { return estado; }

    public String getTituloHecho() { return tituloHecho; }

    public String getMotivo() { return motivo; }


}
