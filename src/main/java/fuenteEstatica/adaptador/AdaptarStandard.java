package fuenteEstatica.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

public class AdaptarStandard implements AdaptadorCsv {

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    try {

      String latStr = fila.get("Latitud");
      String lonStr = fila.get("Longitud");
      String fechaStr = fila.get("Fecha");

      if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {;
        return null;
      }

      double lat = Double.parseDouble(latStr.trim());
      double lon = Double.parseDouble(lonStr.trim());
      String titulo = fila.getOrDefault("Titulo", "Sin título").trim().toLowerCase();
      String descripcion = fila.getOrDefault("Descripcion", "").trim().toLowerCase();
      String categoria = fila.getOrDefault("Categoria", "Otro").trim().toLowerCase();
      String provincia = fila.getOrDefault("Provincia", "Otro").trim().toLowerCase();
      LocalDate fecha = FechaParser.parsear(fechaStr.trim());
      LocalDateTime fechaHecho = fecha.atStartOfDay();

      return new Hecho(fechaHecho, new Ubicacion(lat, lon, provincia), categoria, descripcion, titulo);
    } catch (Exception e) {
      throw new RuntimeException("Error adaptando fila estándar: " + fila, e);
    }
  }

  @Override
  public char separador() {
    return ',';
  }
}
