package fuenteEstatica.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

public class AdaptadorPersonalizado implements AdaptadorCsv {

  private char separador;
  private String titulo;
  private String descripcion;
  private String categoria;
  private String latitud;
  private String longitud;
  private String fecha;
  private String provincia;


  public AdaptadorPersonalizado(String fecha, String latitud, String longitud,
                                String categoria, String descripcion, String titulo, char separador, String provincia) {
    if (fecha == null || latitud == null || longitud == null || titulo == null || descripcion == null || categoria == null) {
      throw new IllegalArgumentException("Faltan campos obligatorios para el adaptador personalizado.");
    }
    if (!Validador.separadoresValidos(separador)) {
      throw new IllegalArgumentException("Separador Invalido.");
    }

    this.fecha = fecha.toLowerCase();
    this.latitud = latitud.toLowerCase();
    this.longitud = longitud.toLowerCase();
    this.categoria = categoria.toLowerCase();
    this.descripcion = descripcion.toLowerCase();
    this.titulo = titulo.toLowerCase();
    this.separador = separador;
    this.provincia = provincia;
  }

  @Override
  public char separador() {
    return separador;
  }

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    try {
      String latStr = fila.get(latitud);
      String lonStr = fila.get(longitud);
      String fechaStr = fila.get(fecha);
      String titulo = fila.get(this.titulo);
      String descripcion = fila.get(this.descripcion);
      String categoria = fila.get(this.categoria);
      String provincia = fila.get(this.provincia);

      if (
          fechaStr == null || fechaStr.isBlank() ||
              latStr == null || latStr.isBlank() ||
              lonStr == null || lonStr.isBlank() ||
              titulo == null || titulo.isBlank() ||
              descripcion == null || descripcion.isBlank() ||
              categoria == null || categoria.isBlank() ||
              !Validador.esNumero(latStr) || !Validador.esNumero(lonStr)
      ) {
        return null;
      }

      double lat = Validador.parsearDoubleSeguro(latStr);
      double lon = Validador.parsearDoubleSeguro(lonStr);
      LocalDate fecha = FechaParser.parsear(fechaStr.trim());

      LocalDateTime fechaHecho = fecha.atStartOfDay();
      return new Hecho(fechaHecho, new Ubicacion(lat, lon, provincia), categoria, descripcion, titulo);

    } catch (Exception e) {
      System.out.println("Error adaptando fila: " + fila);
      return null;
    }
  }

}
