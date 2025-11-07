package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import repositorios.RepositorioConsensuados;

@Entity
@DiscriminatorValue("MULTIPLES_MENCIONES")
public class MultiplesMenciones extends FiltroConsenso {

  public String getNombre() {
    return "MultiplesMenciones"; // Corregido "MultiplesElecciones"
  }

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    // Requisito: "y ninguna otra fuente del nodo contiene otro de igual título pero diferentes atributos"
    // `listaRegistros` contiene todos los hechos con el mismo título.
    // Si su tamaño es 1, significa que SOLO existe este registro (con estos atributos)
    // para este título, por lo tanto, no hay conflicto.
    boolean noHayConflicto = listaRegistros.size() == 1;

    return cantidadSeRepiteElMismoHecho >= 2 && noHayConflicto;
  }
}