package fuenteProxy.demo.adapter;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.util.Map;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "adaptador_demo")
public abstract class AdaptadorFuenteDemo {

  @Id
  @GeneratedValue
  protected Long id;

  public AdaptadorFuenteDemo() {}

  public abstract Hecho adaptar(Map<String, Object> datos);
}
