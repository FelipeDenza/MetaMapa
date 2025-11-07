package Estadisticas;

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
public class EstadisticaCategoria extends Estadistica {



  @Column
  private String categoria;

  public EstadisticaCategoria() {}

  public EstadisticaCategoria(   String categoria, LocalDateTime fecha) {
    this.categoria= categoria;
    fechaInicio = fecha;
  }

  @Override
  public String toString() {
    return this.categoria; // Devuelve el string de la categoría
  }
}