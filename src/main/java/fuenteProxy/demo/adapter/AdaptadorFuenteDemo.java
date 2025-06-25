package fuenteProxy.demo.adapter;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.util.Map;

public interface AdaptadorFuenteDemo {
  Hecho adaptar(Map<String, Object> datos);
}
