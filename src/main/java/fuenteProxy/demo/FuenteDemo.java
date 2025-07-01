package fuenteProxy.demo;

import dominio.Informacion.Fuente;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import dominio.Informacion.Hecho;

public class FuenteDemo implements Fuente {
  Conexion conexion;
  String urlConexion;
  private LocalDateTime ultimaConsulta;
  private final List<Hecho> hechosCargados = new ArrayList<>();
  private AdaptadorFuenteDemo adaptador;

  public FuenteDemo(String urlConexion, Conexion conexion,AdaptadorFuenteDemo adaptador, LocalDateTime ultimaConsulta) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
    this.adaptador = adaptador;
    this.ultimaConsulta = ultimaConsulta;
  }

  public List<Hecho> leerHechos(){
    List<Hecho> hechos = new ArrayList<Hecho>();
    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, ultimaConsulta ); // En lugar de hacerlo en el while lo asigna afuera para primera vez

    while(hechoAParsear != null){
        Hecho nuevoHecho = adaptador.adaptar(hechoAParsear);
      // Agrega a los hechos el nuevo hecho que resulta de parsear el mapa
      hechos.add(nuevoHecho);
      hechosCargados.add(nuevoHecho);

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
    return hechos;
  }

  public List<Hecho> getHechosCargados() {
    return hechosCargados;
  }

}
