package Estadisticas;

import java.time.LocalDateTime;
import java.util.logging.Formatter;
import javax.persistence.*;

@Entity
public class EstadisticaCategoria extends Estadistica {

  @Column
  private String categoria;

  public EstadisticaCategoria() {}

  public EstadisticaCategoria(String categoria, LocalDateTime fecha) {
    this.categoria= categoria;
    fechaInicio = fecha;
  }

  @Override
  public String toString() {
    return this.categoria;
  }

    public LocalDateTime getFechaInicio() {
      return this.fechaInicio;
  }

    public String getCategoria() {
      return this.categoria;
    }
}