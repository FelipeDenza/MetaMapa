package Estadisticas;

import dominio.Informacion.Ubicacion.Provincias;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Entity
public class ProviniciaPorCategoria extends Estadistica { // <-- Hereda el @Id

  @Column
  private int cantidad;

  @Column
  private String categoria;


  @Enumerated(EnumType.STRING)
  private Provincias provincia;

  @Column
  private LocalDateTime fechaInicio;

  public ProviniciaPorCategoria() {}


  public ProviniciaPorCategoria(LocalDateTime fechaInicio, Provincias provincia, String categoria, int cantidad) {
    this.fechaInicio = fechaInicio;
    this.provincia = provincia;
    this.categoria = categoria;
    this.cantidad = cantidad;
  }

  @Override
  public String toString() {
    String prov = (this.provincia != null) ? this.provincia.toString() : "Provincia desconocida";
    String cat = (this.categoria != null) ? this.categoria : "Categoría desconocida";
    return prov + " (" + cat + ")";
  }

}
