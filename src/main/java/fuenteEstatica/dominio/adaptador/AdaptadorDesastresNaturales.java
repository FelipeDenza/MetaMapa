package fuenteEstatica.dominio.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdaptadorDesastresNaturales implements AdaptadorCsv {

  private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

  @Override
  public char separador() {
    return ',';
  }
  @Override
  public HechoDto adaptar(Map<String, String> fila) {
    try {
      String latStr = fila.get("lat");
      String lonStr = fila.get("lng");
      String fechaStr = fila.get("fecha");

      if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {
        System.out.println("Fila con datos faltantes: " + fila);
        return null;
      }


      double lat = Double.parseDouble(latStr.trim());
      double lon = Double.parseDouble(lonStr.trim());
      LocalDate fecha = FechaParser.parsear(fila.get("fecha"));
      String titulo = "Evento en " + fila.getOrDefault("municipio", "Zona desconocida");
      String descripcion = fila.getOrDefault("causa_desc", "Sin descripción");
      String categoria = fila.getOrDefault("causa", "Otro");

      return new HechoDto(fecha, new UbicacionDto(lat, lon), categoria, descripcion, titulo);

    } catch (Exception e) {
      System.out.println("Error adaptando fila: " + fila);
      return null;
    }
  }


}
