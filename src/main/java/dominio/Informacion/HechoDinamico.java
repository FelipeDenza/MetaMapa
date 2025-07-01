package dominio.Informacion;

public class HechoDinamico {
  Hecho hecho;
  EstadoHechoDinamico estado;
  public HechoDinamico(Hecho h){
    this.hecho = h;
    this.estado = EstadoHechoDinamico.AEVALUAR;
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

  public void modificarHecho(Hecho hecho) {
    this.hecho = hecho;
    this.estado = EstadoHechoDinamico.AEVALUAR;
  }
}
