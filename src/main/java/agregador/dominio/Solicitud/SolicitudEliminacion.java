package agregador.dominio.Solicitud;

import agregador.dominio.Informacion.DetectorDeSpam;

public class SolicitudEliminacion {
    private String tituloHecho;
    private String motivo;
    private EstadoSolicitud estado;

    public enum EstadoSolicitud { PENDIENTE, ACEPTADA, RECHAZADA }

    public SolicitudEliminacion(String tituloHecho, String motivo) {
        this.tituloHecho = tituloHecho;
        this.motivo = motivo;
        this.estado = EstadoSolicitud.PENDIENTE;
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

    public String getTituloHecho() { return tituloHecho; }

    public String getMotivo() { return motivo; }
}
