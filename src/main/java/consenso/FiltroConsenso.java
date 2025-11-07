package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import repositorios.RepositorioConsensuados;


import javax.persistence.*;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoFiltroConsenso")
public abstract class FiltroConsenso {

  @Id
  @GeneratedValue
  private Long id;

  public abstract String getNombre();

  /**
   * Define la lógica de negocio para determinar si un hecho es consensuado.
   *
   * @param registro El registro específico que se está evaluando.
   * @param listaRegistros Todos los registros que comparten el MISMO TÍTULO (incluyendo el actual).
   * @param fuentesTotales El número total de fuentes en el sistema.
   * @return true si el registro cumple el consenso, false en caso contrario.
   */
  public abstract boolean esConsensuado(
      RegistroHechoConsenso registro,
      List<RegistroHechoConsenso> listaRegistros,
      int fuentesTotales
  );

  // --- MÉTODO ELIMINADO ---
  // public abstract List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo);
  // Esta responsabilidad ahora recae en el Repositorio, que será consultado
  // usando la relación ManyToMany de RegistroHechoConsenso.
}