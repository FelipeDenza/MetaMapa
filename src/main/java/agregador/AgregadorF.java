package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import java.util.stream.Collectors;
import java.util.ArrayList;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.ManyToMany;

@Entity
public class AgregadorF extends Fuente{

  @ManyToMany
  private List<Fuente> fuentes = new ArrayList<>();
  public AgregadorF() {
    super.setNombre("Agregador");;
    this.setEsExterna(false);
  }

  @Override
  public List<Hecho> leerHechos(){
      return fuentes.stream()
          .flatMap(f -> leerFuente(f).stream())
          .collect(Collectors.toList());
      //agregar si faltan mas hechos
  }
  private void actualizarNombreCompuesto() {
    // 1. Recolecta todos los nombres de la lista 'fuentes'
    List<String> nombres = this.fuentes.stream()
        .map(Fuente::getNombre)
        .collect(Collectors.toList());

    // 2. Únelos con una coma y un espacio
    String listaDeNombres = String.join(", ", nombres);

    // 3. Crea el nombre final con el prefijo
    String nombreCompuesto = "Agregador: " + listaDeNombres;

    // 4. Establece el nombre usando el setter de la clase padre 'Fuente'
    super.setNombre(nombreCompuesto);
  }

  @Override
  public void setNombre(String nombre) {
    super.setNombre(nombre);
  }


  public void addFuente(Fuente fuente){

    fuentes.add(fuente);
    actualizarNombreCompuesto();

  }

  private List<Hecho> leerFuente(Fuente fuente){
    return fuente.leerHechos();
  }
}
