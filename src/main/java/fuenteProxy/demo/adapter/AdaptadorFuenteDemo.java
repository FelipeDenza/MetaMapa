package fuenteProxy.demo.adapter;
import dominio.Informacion.Hecho;
import java.util.Map;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoAdaptador")
public abstract class AdaptadorFuenteDemo {

  @Id
  @GeneratedValue
  private Long id;

  public abstract Hecho adaptar(Map<String, Object> datos);
}
