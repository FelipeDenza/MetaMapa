package Estadisticas;

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
public class EstadisticaHoraPorCategoria extends Estadistica {

  @Column
  private String categoria;

  @Column
  private int hora;

  public EstadisticaHoraPorCategoria() {}

  public EstadisticaHoraPorCategoria(String categoria, int hora, LocalDateTime fecha) {
    this.categoria = categoria;
    this.hora = hora;
    this.fechaInicio = fecha; // Heredado de Estadistica
  }

  @Override
  public String toString() {
    String hora = String.valueOf(this.hora);
    String cat = (this.categoria != null) ? this.categoria : "Categoría desconocida";
    return cat + " (" + hora + ")";
  }


    public Object getCategoria() {
      return this.categoria;
    }

    public int getHora() {
      return this.hora;
    }
}