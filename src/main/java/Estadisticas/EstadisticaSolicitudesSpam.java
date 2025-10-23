package Estadisticas;

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
public class EstadisticaSolicitudesSpam extends Estadistica {
  @Column
  private Integer cantidadSpam;

  public EstadisticaSolicitudesSpam() {}

  public EstadisticaSolicitudesSpam(Integer cantidad) {
    this.cantidadSpam = cantidad;
    fechaInicio = LocalDateTime.now();
  }
}
