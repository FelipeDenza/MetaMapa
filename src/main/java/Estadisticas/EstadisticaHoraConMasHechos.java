package Estadisticas;

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
public class EstadisticaHoraConMasHechos extends Estadistica {
  @Column
  private LocalDateTime hora;



  public EstadisticaHoraConMasHechos(LocalDateTime hora, LocalDateTime fecha) {
    this.hora= hora;
    fechaInicio = fecha;
  }

  public EstadisticaHoraConMasHechos() {

  }
}
