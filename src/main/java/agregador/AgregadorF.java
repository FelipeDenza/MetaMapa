package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class AgregadorF implements Fuente{
  private List<Fuente> fuentes = new ArrayList<>(); //agregar fuentes proxy cuando se construyen

  public AgregadorF() {}

  @Override
  public boolean esExterna() {return false;}

  @Override
  public String getNombre() {return "Agregador";}

  @Override
  public List<Hecho> leerHechos(){
      return fuentes.stream()
          .flatMap(f -> leerFuente(f).stream())
          .collect(Collectors.toList());
      //agregar si faltan mas hechos
  }

  private List<Hecho> leerFuente(Fuente fuente){
    return fuente.leerHechos();
  }
}
