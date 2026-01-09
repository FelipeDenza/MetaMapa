package fuenteProxy.demo.adapter;

import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDateTime;
import java.util.Map;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("EXTERNO_EJEMPLO")
public class AdaptadorSistemaExternoEjemplo extends  AdaptadorFuenteDemo {


  @Override
  public Hecho adaptar(Map<String, Object> datos) {
    String titulo = (String) datos.get("titulo");
    String descripcion = (String) datos.get("descripcion");
    String categoria = (String) datos.get("categoria");
    String provincia = (String) datos.get("provincia");
    double latitud = ((Number) datos.get("latitud")).doubleValue();
    double longitud = ((Number) datos.get("longitud")).doubleValue();
      String fechaString = (String) datos.get("fecha");

      if (fechaString == null) {
          fechaString = (String) datos.get("fechaDelSuceso");
      }

      if (fechaString == null) {
          throw new IllegalArgumentException("No se encontró fecha ni fechaDelSuceso en: " + datos);
      }

      LocalDateTime fecha = LocalDateTime.parse(fechaString);

    return new Hecho(fecha, new Ubicacion(longitud, latitud,  provincia), categoria, descripcion, titulo);
  }
}
