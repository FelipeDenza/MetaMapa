package fuenteEstatica.dominio.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdaptadorMuertesViales implements AdaptadorCsv {
  private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");

  @Override
  public char separador() {
    return ';';
  }

  @Override
  public HechoDto adaptar(Map<String, String> fila) {
    try {
      String latStr = fila.get("latitud");
      String lonStr = fila.get("longitud");
      String fechaStr = fila.get("fecha_hecho");

      if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {
        return null;
      }
      String titulo = "Muerte en " + fila.getOrDefault("provincia_nombre", "desconocido");
      String descripcion = "Víctima: " + fila.getOrDefault("victima_sexo", "N/A");
      String categoria = fila.getOrDefault("modo_produccion_hecho", "Otro");

      double lat = Double.parseDouble(latStr.trim());
      double lon = Double.parseDouble(lonStr.trim());

      LocalDate fecha = FechaParser.parsear(fechaStr.trim());
      return new HechoDto(fecha, new UbicacionDto(lat, lon), categoria, descripcion, titulo);

    } catch (Exception e) {
      throw new RuntimeException("Error al adaptar fila: " + fila + "\n → " + e.getMessage());
    }
  }

}