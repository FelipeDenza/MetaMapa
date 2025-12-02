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
    LocalDateTime fecha = LocalDateTime.parse((String) datos.get("fechaDelSuceso"));

    return new Hecho(fecha, new Ubicacion(longitud, latitud,  provincia), categoria, descripcion, titulo);
  }
}
