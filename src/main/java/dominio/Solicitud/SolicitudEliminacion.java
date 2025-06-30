package dominio.Solicitud;

public class SolicitudEliminacion {
    private String tituloHecho;
    private String motivo;
    private EstadoSolicitud estado;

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
