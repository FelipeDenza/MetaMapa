package fuenteEstatica.dominio.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.util.Map;

public class AdaptarStandard implements AdaptadorCsv {

  @Override
  public HechoDto adaptar(Map<String, String> fila) {
    try {

      String latStr = fila.get("latitud");
      String lonStr = fila.get("longitud");
      String fechaStr = fila.get("fecha");

      if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {;
        return null;
      }

      double lat = Double.parseDouble(latStr.trim());
      double lon = Double.parseDouble(lonStr.trim());
      String titulo = fila.getOrDefault("titulo", "Sin título");
      String descripcion = fila.getOrDefault("descripcion", "");
      String categoria = fila.getOrDefault("categoria", "Otro");
      LocalDate fecha = FechaParser.parsear(fechaStr.trim());
      return new HechoDto(fecha, new UbicacionDto(lat, lon), categoria, descripcion, titulo);
    } catch (Exception e) {
      throw new RuntimeException("Error adaptando fila estándar: " + fila, e);
    }
  }

  @Override
  public char separador() {
    return ',';
  }
}
