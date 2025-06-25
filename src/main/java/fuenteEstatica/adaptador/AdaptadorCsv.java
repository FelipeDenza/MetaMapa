package fuenteEstatica.adaptador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.util.Map;

public interface AdaptadorCsv {
  Hecho adaptar(Map<String, String> fila);
  char separador();
}
