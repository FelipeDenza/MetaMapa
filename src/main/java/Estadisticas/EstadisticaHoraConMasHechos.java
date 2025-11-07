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
  @Override
  public String toString() {
    if (this.hora == null) {
      return "Sin datos";
    }
    return this.hora.getHour() + ":00 hs";
  }
}
