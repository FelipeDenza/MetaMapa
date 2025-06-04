package globalDtos;


public class UbicacionDto {
  private int longitud;
  private int latitud;
  private String pais;


  public UbicacionDto(int longitud, int latitud) {
    this.longitud = longitud;
    this.latitud = latitud;
  }

  public int getLongitud() {
    return longitud;
  }

  public void setLongitud(int longitud) {
    this.longitud = longitud;
  }

  public int getLatitud() {
    return latitud;
  }

  public void setLatitud(int latitud) {
    this.latitud = latitud;
  }

  public String getPais() {
    return pais;
  }

  public void setPais(String pais) {
    this.pais = pais;
  }
}