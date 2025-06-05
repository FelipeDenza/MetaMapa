package fuenteProxy.dominio.demo;

import java.time.LocalDateTime;
import java.util.Map;

public interface Conexion {
  //localdate puede ser null
  //asumimos que empieza en el primer hecho
  //asumimos que respeta el orden de nuestros hechos
  Map<String, Object> siguienteHecho(String url, LocalDateTime fechaUltimaConsulta );
}
