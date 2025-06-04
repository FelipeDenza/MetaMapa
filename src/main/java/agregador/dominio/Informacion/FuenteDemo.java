package agregador.dominio.Informacion;

import fuenteProxy.dominio.Conexion;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FuenteDemo implements Fuente{
  Conexion conexion;
  String urlConexion;

  public FuenteDemo(Conexion conexion){
    this.conexion = conexion;
  }

  //REVISAR ESTA RE CROTO
  private List<Hecho> iterarRecibidos(){
    List<Hecho> hechos = new ArrayList<Hecho>();
    Map<String, Object> hechoAParsear;

    while(!(hechoAParsear = conexion.siguienteHecho(urlConexion,null)).isEmpty()){
      LocalDate fecha = (LocalDate)(hechoAParsear.get("fecha"));
      UbicacionDto ubicacion = new UbicacionDto((int)hechoAParsear.get("longitud"), (int)hechoAParsear.get("latitud"));
      String categoria = hechoAParsear.get("categoria").toString();
      String descripcion = hechoAParsear.get("descripcion").toString();
      String titulo = hechoAParsear.get("titulo").toString();
      hechos.add(new Hecho(fecha,ubicacion,categoria,descripcion,titulo));
    }

    return hechos;
  }

  public List<Hecho> leerHechos(){
    return iterarRecibidos();
  };
}

/*  private List<Hecho> iterarRecibidos(){
    List<Hecho> hechos = new ArrayList<Hecho>();
    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, null); // En lugar de hacerlo en el while lo asigna afuera para primera vez
    while(hechoAParsear != null){ // Cambie el while porque habia un tema con preguntar el isEmpty sobre un posible NULL
      // Parsea los datos
      LocalDate fecha = (LocalDate)(hechoAParsear.get("fecha"));
      Ubicacion ubicacion = new Ubicacion((int)hechoAParsear.get("longitud"), (int)hechoAParsear.get("latitud"));
      String categoria = hechoAParsear.get("categoria").toString();
      String descripcion = hechoAParsear.get("descripcion").toString();
      String titulo = hechoAParsear.get("titulo").toString();

      // Agrega a los hechos el nuevo hecho que resulta de parsear el mapa
      hechos.add(new Hecho(fecha,ubicacion,categoria,descripcion,titulo));

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, null); // Cuando termina el bucle pide otro
    }
    return hechos;
  }

  public List<Hecho> leerHechos(){
    return iterarRecibidos();
  };
}*/
