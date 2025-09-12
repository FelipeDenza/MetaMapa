package fuenteEstatica.adaptador;

import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;


// FIAJRSE
public class AdaptadorVictimasEstado implements AdaptadorCsv {

  @Override
  public char separador() {
    return ';';
  }

  @Override
  public Hecho adaptar(Map<String, String> fila) {
    return new Hecho(
        LocalDateTime.parse(fila.get("Fecha de Deceso")),
        new Ubicacion(
            Double.parseDouble(fila.get("Latitud")),
            Double.parseDouble(fila.get("Longitud"))
            ),
        "Femicidios",
        fila.get("Circunstancias"),
        fila.get("Nombre")
        );
  }
}
