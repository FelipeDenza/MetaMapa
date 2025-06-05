package fuenteEstatica.dominio.adaptador;

import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.util.Map;


// FIAJRSE
public class AdaptadorVictimasEstado implements AdaptadorCsv {

  @Override
  public char separador() {
    return ';';
  }

  @Override
  public HechoDto adaptar(Map<String, String> fila) {
    return new HechoDto(
        LocalDate.parse(fila.get("Fecha de Deceso")),
        new UbicacionDto(
            Double.parseDouble(fila.get("Latitud")),
            Double.parseDouble(fila.get("Longitud"))
            ),
        "Femicidios",
        fila.get("Circunstancias"),
        fila.get("Nombre")
        );
  }
}
