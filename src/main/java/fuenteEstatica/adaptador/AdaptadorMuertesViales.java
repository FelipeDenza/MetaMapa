package fuenteEstatica.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdaptadorMuertesViales implements AdaptadorCsv {
  private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");

  @Override
  public char separador() {
    return ';';
  }

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    try {
      String latStr = fila.get("latitud");
      String lonStr = fila.get("longitud");
      String fechaStr = fila.get("fecha_hecho");

      if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {
        return null;
      }

      String provincia = fila.getOrDefault("provincia_nombre", "desconocido").trim().toLowerCase();
      String id_hecho = fila.getOrDefault("id_hecho", "desconocido").trim().toLowerCase();
      String registroInvolucrado = fila.getOrDefault("tipo_persona_id", "desconocido").trim().toLowerCase();
      String titulo = "Muerte en " + provincia + ", identificador: " + id_hecho;
      String descripcion = "Persona involucrada: " + registroInvolucrado;
      String categoria = fila.getOrDefault("modo_produccion_hecho", "Otro").trim().toLowerCase();

      double lat = Double.parseDouble(latStr.trim());
      double lon = Double.parseDouble(lonStr.trim());

      LocalDate fecha = FechaParser.parsear(fechaStr.trim());
      LocalDateTime fechaHecho = fecha.atStartOfDay();
      return new Hecho(fechaHecho, new Ubicacion(lon, lat, provincia), categoria, descripcion, titulo);

    } catch (Exception e) {
      throw new RuntimeException("Error al adaptar fila: " + fila + "\n → " + e.getMessage());
    }
  }

}