package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.ManyToMany;

@Entity
public class AgregadorF extends Fuente{

  @ManyToMany
  private List<Fuente> fuentes = new ArrayList<>();
  public AgregadorF() {
    this.setNombre("Agregador");
    this.setEsExterna(false);
  }

  @Override
  public List<Hecho> leerHechos(){
      return fuentes.stream()
          .flatMap(f -> leerFuente(f).stream())
          .collect(Collectors.toList());
      //agregar si faltan mas hechos
  }

  public void addFuente(Fuente fuente){
    fuentes.add(fuente);
  }

  private List<Hecho> leerFuente(Fuente fuente){
    return fuente.leerHechos();
  }
}
