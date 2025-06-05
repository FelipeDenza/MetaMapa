package fuenteProxy.dominio.demo.adapter;

import globalDtos.HechoDto;
import java.util.Map;

public interface AdaptadorFuenteDemo {
  HechoDto adaptar(Map<String, Object> datos);
}
