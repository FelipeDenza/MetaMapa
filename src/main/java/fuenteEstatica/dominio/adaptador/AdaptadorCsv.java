package fuenteEstatica.dominio.adaptador;

import globalDtos.HechoDto;
import java.util.Map;

public interface AdaptadorCsv {
  HechoDto adaptar(Map<String, String> fila);
  char separador();
}
