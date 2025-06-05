package agregador.dominio.Solicitud;

import agregador.dominio.exceptions.SeIngresoValorVacio;

public class SolicitudEliminacion {
    private String tituloHecho;
    private String motivo;
    private EstadoSolicitud estado;

    public SolicitudEliminacion(String tituloHecho, String motivo) {
        this.tituloHecho = tituloHecho;
        this.motivo = motivo;

        if(motivo.isEmpty() || tituloHecho.isEmpty()){
            throw new RuntimeException("El titulo ni Motivo no puede ser vacio");
        }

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

    public EstadoSolicitud getEstado() { return estado; }

    public String getTituloHecho() { return tituloHecho; }

    public String getMotivo() { return motivo; }
}
