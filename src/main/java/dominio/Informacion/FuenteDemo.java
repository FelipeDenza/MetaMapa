package dominio.Informacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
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
      Ubicacion ubicacion = new Ubicacion((int)hechoAParsear.get("longitud"), (int)hechoAParsear.get("latitud"));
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
