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


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoFiltroConsenso")
public abstract class FiltroConsenso {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  String Nombre;

  public abstract String getNombre();

  public abstract boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales);

  public abstract List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo);

}
