package ar.edu.utn.frba.dds.dominio.Solicitud;

import ar.edu.utn.frba.dds.dominio.Informacion.DetectorDeSpam;

public class SolicitudEliminacion {
    private String tituloHecho;
    private String motivo;
    private EstadoSolicitud estado;
    private DetectorDeSpam detectorDeSpam;

    public enum EstadoSolicitud { PENDIENTE, ACEPTADA, RECHAZADA }
    public SolicitudEliminacion(String tituloHecho, String motivo, DetectorDeSpam detectorDeSpam) {
        this.tituloHecho = tituloHecho;
        this.motivo = motivo;
        this.detectorDeSpam = detectorDeSpam;
    }

    public void inicializar() {
        if (this.detectorDeSpam.esSpam(this.motivo)) {
            this.aceptar();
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

    public String getTituloHecho() {
        return tituloHecho;
    }
}
