package ar.edu.utn.frba.dds.dominio.Informacion;

public class Ubicacion {
  public int longitud;
  public int latitud;
  public String pais;

  public Ubicacion(int longitud, int latitud) {
    this.longitud = longitud;
    this.latitud = latitud;
    // this.pais = ubicarPais(longitud,latitud);

  }

  //private String ubicarPais(int longitud, int latitud) {
  //en base a la latitud y logintud retorna el pais
  //}
}
