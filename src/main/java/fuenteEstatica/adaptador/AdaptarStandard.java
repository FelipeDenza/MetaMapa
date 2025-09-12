package fuenteEstatica.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

public class AdaptarStandard implements AdaptadorCsv {

  @Override
  public Hecho adaptar(Map<String, String> fila) {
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
      LocalDateTime fecha = FechaParser.parsear(fechaStr.trim());
      return new Hecho(fecha, new Ubicacion(lat, lon), categoria, descripcion, titulo);
    } catch (Exception e) {
      throw new RuntimeException("Error adaptando fila estándar: " + fila, e);
    }
  }

  @Override
  public char separador() {
    return ',';
  }
}
