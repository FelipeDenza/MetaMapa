package dto;

public class HechoParaMapaDTO {

  private String titulo;
  private double latitud; // Simple
  private double longitud; // Simple

  public HechoParaMapaDTO(String titulo, double latitud, double longitud) {
    this.titulo = titulo;
    this.latitud = latitud;
    this.longitud = longitud;
  }


  public String getTitulo() { return titulo; }
  public double getLatitud() { return latitud; }
  public double getLongitud() { return longitud; }
}