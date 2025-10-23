package fuenteProxy.demo.adapter;

import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDateTime;
import java.util.Map;
import javax.persistence.Entity;

@Entity
public class AdaptadorSistemaExternoEjemplo extends  AdaptadorFuenteDemo {

  // Por cada sistema externo hay que adaptar los datos entrantes para poder convertirlos en
  // hechos


  @Override
  public Hecho adaptar(Map<String, Object> datos) {
    String titulo = (String) datos.get("titulo");
    String descripcion = (String) datos.get("descripcion");
    String categoria = (String) datos.get("categoria");
    double latitud = (int) datos.get("latitud");
    double longitud = (int)datos.get("longitud");
    LocalDateTime fecha = (LocalDateTime)(datos.get("fecha"));

    return new Hecho(fecha, new Ubicacion(latitud, longitud), categoria, descripcion, titulo);
  }
}
