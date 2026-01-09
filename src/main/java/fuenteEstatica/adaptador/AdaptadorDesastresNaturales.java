package fuenteEstatica.adaptador;

import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDateTime;
import java.util.Map;

public class AdaptadorDesastresNaturales implements AdaptadorCsv {

  @Override
  public char separador() {
    return ';';
  }

  private String getAny(Map<String, String> fila, String... keys) {
    for (String k : keys) {
      String v = fila.get(k);
      if (v != null && !v.isBlank()) return v.trim();
    }
    return "";
  }

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    try {
      // Map keys are lowercased by ScannerCSV
      String latStr = getAny(fila, "latitude", "lat", "latitud");
      String lonStr = getAny(fila, "longitude", "lon", "longitud");

      // country/location/province: intentar varias columnas posibles
      String country = getAny(fila, "country", "country name", "admin0_name", "admin0", "iso");
      if (country.isBlank()) country = "País no especificado";

      String location = getAny(fila, "location", "location_name", "location_name ", "location name", "place");
      String admin1 = getAny(fila, "admin1_name", "adm1_name", "region", "region name", "admin unit");
      String provincia = !admin1.isBlank() ? admin1 : (!location.isBlank() ? location : "Otro");

      // Fecha: preferir start year/month/day, pero intentar otras variantes
      String anioStr = getAny(fila, "start year", "start_year", "startyear", "year");
      String mesStr = getAny(fila, "start month", "start_month", "startmonth", "month");
      String diaStr = getAny(fila, "start day", "start_day", "startday", "day");

      LocalDateTime fecha = null;

      if (!anioStr.isBlank()) {
        try {
          int anio = Integer.parseInt(anioStr);
          int mes = mesStr.isBlank() ? 1 : Integer.parseInt(mesStr);
          int dia = diaStr.isBlank() ? 1 : Integer.parseInt(diaStr);
          fecha = LocalDateTime.of(anio, Math.max(1, mes), Math.max(1, dia), 0, 0);
        } catch (Exception ignored) {
          fecha = null;
        }
      } else {
        // intentar fecha combinada (ej. entry date, start date)
        String fechaComp = getAny(fila, "start date", "entry date", "date");
        if (!fechaComp.isBlank()) {
          try {
            // Formatos pueden variar; intentar yyyy-MM-dd
            fecha = LocalDateTime.parse(fechaComp + "T00:00:00");
          } catch (Exception ignored) {
            fecha = null;
          }
        }
      }

      double lat = 0.0;
      double lon = 0.0;
      boolean hasCoords = false;
      try {
        if (!latStr.isBlank() && !lonStr.isBlank()) {
          lat = Double.parseDouble(latStr.replace(',', '.'));
          lon = Double.parseDouble(lonStr.replace(',', '.'));
          hasCoords = true;
        }
      } catch (Exception e) {
        hasCoords = false;
      }

      // Si no hay coordenadas, poner 0,0
      Ubicacion ubicacion = hasCoords ? new Ubicacion(lon, lat, provincia) : new Ubicacion(0, 0, provincia);

      String tipo = getAny(fila, "disaster type", "type", "event type");
      if (tipo.isBlank()) tipo = "Tipo no especificado";
      String subtipo = getAny(fila, "disaster subtype", "subtype", "subtype name");
      if (subtipo.isBlank()) subtipo = "Subtipo no especificado";
      String lugar = !location.isBlank() ? location : provincia;
      String muertes = getAny(fila, "total deaths", "total_deaths", "no. deaths", "deaths");
      if (muertes.isBlank()) muertes = "No informado";

      String titulo = "Desastre en " + country + " - " + tipo;
      String descripcion = "Ubicación: " + lugar + ", Subtipo: " + subtipo + ", Muertes: " + muertes;
      String categoria = tipo;

      return new Hecho(fecha, ubicacion, categoria, descripcion, titulo);

    } catch (Exception e) {
      return null;
    }
  }
}
