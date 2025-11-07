package dominio.Criterio;

import dominio.Informacion.Hecho;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoCriterio")
public abstract class Criterio {

  @Id
  @GeneratedValue
  private Long id;

  public Criterio() {
  }

  public abstract String getNombre();


  public abstract boolean aplica(Hecho hecho);
}

