package ar.edu.utn.frba.dds;
import  ar.edu.utn.frba.dds.Informacion.Hecho;


public class Solicitud {
  Hecho hecho;
  String descripcion;

  public Solicitud(Hecho hecho, String descripcion) {
    this.hecho = hecho;
    this.descripcion = descripcion;
  }

  public Hecho getHecho() {
    return hecho;
  }

  public String getDescripcion() {
    return descripcion;
  }

}
