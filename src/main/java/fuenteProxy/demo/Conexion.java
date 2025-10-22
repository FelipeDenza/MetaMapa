package fuenteProxy.demo;

import java.time.LocalDateTime;
import java.util.Map;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoConexion")
public abstract class  Conexion {

  @Id
  @GeneratedValue
  private long id;

  //localdate puede ser null
  //asumimos que empieza en el primer hecho
  //asumimos que respeta el orden de nuestros hechos
  public abstract Map<String, Object> siguienteHecho(String url, LocalDateTime fechaUltimaConsulta );
}
