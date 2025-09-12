package fuenteProxy.demo.adapter;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.util.Map;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.ManyToMany;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class AdaptadorFuenteDemo {

  @Id
  @GeneratedValue
  private Long id;

  public abstract Hecho adaptar(Map<String, Object> datos);
}
