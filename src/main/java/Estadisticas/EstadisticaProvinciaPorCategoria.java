package Estadisticas;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Entity
public class EstadisticaProvinciaPorCategoria extends Estadistica {

  @Column
  private String categoria; // La categoría que se analizó

  @Column
  private String provincia; // El resultado (la provincia top para esa categoría)

  public EstadisticaProvinciaPorCategoria() {}

  public EstadisticaProvinciaPorCategoria(String categoria, String provincia, LocalDateTime fecha) {
    this.categoria = categoria;
    this.provincia = provincia;
    this.fechaInicio = fecha; // Heredado de Estadistica
  }

  @Override
  public String toString() {
    String prov = (this.provincia != null) ? this.provincia.toString() : "Provincia desconocida";
    String cat = (this.categoria != null) ? this.categoria : "Categoría desconocida";
    return prov + " (" + cat + ")";
  }

    public String getCategoria() {
      return this.categoria;
    }

    public String getProvincia() {
      return this.provincia;
    }
}
