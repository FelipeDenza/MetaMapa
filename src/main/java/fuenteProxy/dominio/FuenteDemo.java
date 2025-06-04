package fuenteProxy.dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

import globalDtos.HechoDto;
import globalDtos.UbicacionDto;

public class FuenteDemo {
  Conexion conexion;
  String urlConexion;

  public FuenteDemo(String urlConexion, Conexion conexion) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
  }

  public List<HechoDto> leerHechos(){
    List<HechoDto> hechos = new ArrayList<HechoDto>();
    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, null); // En lugar de hacerlo en el while lo asigna afuera para primera vez
    while(hechoAParsear != null){ // Cambie el while porque habia un tema con preguntar el isEmpty sobre un posible NULL
      // Parsea los datos
      LocalDate fecha = (LocalDate)(hechoAParsear.get("fecha"));
      UbicacionDto ubicacion = new UbicacionDto((int)hechoAParsear.get("longitud"), (int)hechoAParsear.get("latitud"));
      String categoria = hechoAParsear.get("categoria").toString();
      String descripcion = hechoAParsear.get("descripcion").toString();
      String titulo = hechoAParsear.get("titulo").toString();

      // Agrega a los hechos el nuevo hecho que resulta de parsear el mapa
      hechos.add(new HechoDto(fecha,ubicacion,categoria,descripcion,titulo));

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, null); // Cuando termina el bucle pide otro
    }
    return hechos;
  }
}
