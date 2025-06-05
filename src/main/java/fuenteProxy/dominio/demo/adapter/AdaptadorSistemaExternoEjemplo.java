package fuenteProxy.dominio.demo.adapter;

import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.util.Map;

public class AdaptadorSistemaExternoEjemplo implements  AdaptadorFuenteDemo {

  // Por cada sistema externo hay que adaptar los datos entrantes para poder convertirlos en
  // hechos


  @Override
  public HechoDto adaptar(Map<String, Object> datos) {
    String titulo = (String) datos.get("titulo");
    String descripcion = (String) datos.get("descripcion");
    String categoria = (String) datos.get("categoria");
    double latitud = (int) datos.get("latitud");
    double longitud = (int)datos.get("longitud");
    LocalDate fecha = (LocalDate)(datos.get("fecha"));

    return new HechoDto(fecha, new UbicacionDto(latitud, longitud), categoria, descripcion, titulo);
  }
}
