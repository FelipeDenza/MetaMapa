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
  private AdaptadorFuenteDemo adaptador;
  String urlConexion;
  private LocalDateTime ultimaConsulta = LocalDateTime.now().minusHours(1);
  private final List<HechoDto> hechosCargados = new ArrayList<>();

  public FuenteDemo(String urlConexion, Conexion conexion,AdaptadorFuenteDemo adaptador) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
    this.adaptador = adaptador;
  }
  
  @Override
  public List<HechoDto> leerHechos() {
    List<HechoDto> nuevosHechos = new ArrayList<>();
    Map<String, Object> datos = conexion.siguienteHecho(urlConexion, ultimaConsulta);

    while (datos != null) {
      HechoDto hecho = adaptador.adaptar(datos);
      nuevosHechos.add(hecho);
      hechosCargados.add(hecho);
      datos = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
    return nuevosHechos;
  }

  public List<HechoDto> getHechosCargados() {
    return List.copyOf(hechosCargados);
  }



//  public List<HechoDto> leerHechos(){
//    List<HechoDto> hechos = new ArrayList<HechoDto>();
//    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, ultimaConsulta ); // En lugar de hacerlo en el while lo asigna afuera para primera vez
//    while(hechoAParsear != null){ // Cambie el while porque habia un tema con preguntar el isEmpty sobre un posible NULL
//      // Parsea los datos
//      LocalDate fecha = (LocalDate)(hechoAParsear.get("fecha"));
//      UbicacionDto ubicacion = new UbicacionDto((int)hechoAParsear.get("longitud"), (int)hechoAParsear.get("latitud"));
//      String categoria = hechoAParsear.get("categoria").toString();
//      String descripcion = hechoAParsear.get("descripcion").toString();
//      String titulo = hechoAParsear.get("titulo").toString();
//
//      // Agrega a los hechos el nuevo hecho que resulta de parsear el mapa
//      hechos.add(new HechoDto(fecha,ubicacion,categoria,descripcion,titulo));
//
//      // Cuando agrega ese pide el proximo y vuelve a iterar
//      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
//    }
//    ultimaConsulta = LocalDateTime.now();
//    return hechos;
//  }
//
//  public List<HechoDto> getHechosCargados() {
//    return hechosCargados;
//  }

}
