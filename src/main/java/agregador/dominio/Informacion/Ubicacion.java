package agregador.dominio.Informacion;

public class Ubicacion {
  public double longitud;
  public double latitud;
  public String pais;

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
  //private String ubicarPais(int longitud, int latitud) {
  //en base a la latitud y logintud retorna el pais
  //}
}
