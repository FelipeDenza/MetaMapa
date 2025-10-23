package dominio.Informacion.Ubicacion;

import javax.persistence.Embeddable;

@Embeddable
public class Ubicacion {
  public double longitud;
  public double latitud;
  public String pais;

  protected Ubicacion() {}

  public Ubicacion(double longitud, double latitud) {
    this.longitud = longitud;
    this.latitud = latitud;
    // this.pais = ubicarPais(longitud,latitud);

  }
  @Override
  public String toString() {
    return "Ubicacion{" +
        "latitud=" + latitud +
        ", longitud=" + longitud +
        '}';
  }

  public double getLongitud() {
    return longitud;
  }

  public double getLatitud() {
    return latitud;
  }

  public String getPais() {
    return pais;
  }

  public void setLongitud(double longitud) {
    this.longitud = longitud;
  }

  public void setLatitud(double latitud) {
    this.latitud = latitud;
  }

  public void setPais(String pais) {
    this.pais = pais;
  }
  //private String ubicarPais(int longitud, int latitud) {
  //en base a la latitud y logintud retorna el pais
  //}
}
