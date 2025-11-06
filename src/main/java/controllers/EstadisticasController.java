package controllers;

import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EstadisticasController implements WithSimplePersistenceUnit {

  public Map<String, Object> mostrarEstadisticas(){
    Map<String, Object> modelo = new HashMap<>();
    modelo.put("titulo", "Panel de Estadísticas");
    modelo.put("tipos", List.of("categoria", "provincia", "hora", "spam"));
    return modelo;
  }
}
