package globalDtos;


public class UbicacionDto {
  private double longitud;
  private double latitud;
  private String pais;


  public UbicacionDto(double longitud, double latitud) {
    this.longitud = longitud;
    this.latitud = latitud;
  }

  public double getLongitud() {
    return longitud;
  }

  public void setLongitud(double longitud) {
    this.longitud = longitud;
  }

  public double getLatitud() {
    return latitud;
  }

  public void setLatitud(double latitud) {
    this.latitud = latitud;
  }

  public String getPais() {
    return pais;
  }

  public void setPais(String pais) {
    this.pais = pais;
  }
  @Override
  public String toString() {
    return "(" + latitud + ", " + longitud + ")";
  }

}