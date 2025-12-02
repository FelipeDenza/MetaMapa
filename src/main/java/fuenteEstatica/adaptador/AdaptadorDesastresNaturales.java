package fuenteEstatica.adaptador;

import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdaptadorDesastresNaturales implements AdaptadorCsv {

  private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

  @Override
  public char separador() {
    return ';';
  }

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    //System.out.println("Claves del mapa: " + fila.keySet());
    try {
      String latStr = fila.getOrDefault("latitude", "").trim().toLowerCase();
      String lonStr = fila.getOrDefault("longitude", "").trim().toLowerCase();
      String pais = fila.getOrDefault("country", "País no especificado").trim().toLowerCase();
      String anioStr = fila.getOrDefault("start year", "").trim().toLowerCase();
      String mesStr = fila.getOrDefault("start month", "").trim().toLowerCase();
      String diaStr = fila.getOrDefault("start day", "").trim().toLowerCase();
      String provincia = fila.getOrDefault("Region", "Otro").trim().toLowerCase();

      Ubicacion ubicacion;
      LocalDateTime fecha;

      if (latStr.isBlank() || lonStr.isBlank()) {
        ubicacion = new Ubicacion(0, 0, ""); // se podria poner el pais y sacalo por ahi
      } else {
        int lat = (int) Double.parseDouble(latStr);
        int lon = (int) Double.parseDouble(lonStr);
        ubicacion = new Ubicacion(lat, lon, provincia);
      }

      if(anioStr.isBlank() || mesStr.isBlank() || diaStr.isBlank()){
        fecha = null;
      } else {
        int anio = Integer.parseInt(anioStr);
        int mes = mesStr.isBlank() ? 1 : Integer.parseInt(mesStr);
        int dia = diaStr.isBlank() ? 1 : Integer.parseInt(diaStr);
        fecha = LocalDateTime.of(anio, mes, dia, 0, 0);
      }

      String tipo = fila.getOrDefault("disaster type", "Tipo no especificado").trim();
      String subtipo = fila.getOrDefault("disaster subtype", "Subtipo no especificado").trim();
      String lugar = fila.getOrDefault("location", "Ubicación no especificada").trim();
      String muertes = fila.getOrDefault("total deaths", "No informado").trim();

      String titulo = "Desastre en " + pais + " - " + tipo;
      String descripcion = "Ubicación: " + lugar + ", Subtipo: " + subtipo + ", Muertes: " + muertes;
      String categoria = tipo;

      return new Hecho(fecha, ubicacion, categoria, descripcion, titulo);

    } catch (Exception e) {
      //System.out.println("Error adaptando fila: " + fila.get("disno.")); se llena la consola...
      return null;
    }
  }
}
