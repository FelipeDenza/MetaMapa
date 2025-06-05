package fuenteProxy.dominio.demo;

import fuenteProxy.dominio.Fuente;
import fuenteProxy.dominio.demo.adapter.AdaptadorFuenteDemo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

import globalDtos.HechoDto;
import globalDtos.UbicacionDto;

public class FuenteDemo implements Fuente {
  Conexion conexion;
  String urlConexion;
  private LocalDateTime ultimaConsulta = LocalDateTime.now().minusHours(1);
  private final List<HechoDto> hechosCargados = new ArrayList<>();
  private AdaptadorFuenteDemo adaptador;

  public FuenteDemo(String urlConexion, Conexion conexion,AdaptadorFuenteDemo adaptador) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
    this.adaptador = adaptador;
  }

  public List<HechoDto> leerHechos(){
    List<HechoDto> hechos = new ArrayList<HechoDto>();
    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, ultimaConsulta ); // En lugar de hacerlo en el while lo asigna afuera para primera vez

    while(hechoAParsear != null){ // Cambie el while porque habia un tema con preguntar el isEmpty sobre un posible NULL
        HechoDto nuevoHecho = adaptador.adaptar(hechoAParsear);
      // Agrega a los hechos el nuevo hecho que resulta de parsear el mapa
      hechos.add(nuevoHecho);
      hechosCargados.add(nuevoHecho);

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
    return hechos;
  }

  public List<HechoDto> getHechosCargados() {
    return hechosCargados;
  }

}
