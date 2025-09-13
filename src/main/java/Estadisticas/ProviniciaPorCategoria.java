package Estadisticas;

import dominio.Informacion.Ubicacion.Provincias;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import org.hibernate.annotations.Entity;

@Entity
public class ProviniciaPorCategoria extends Estadistica{

  @Column
  private int cantidad;
  @Column
  private String categoria;
  @Column
  private Provincias provincia;
  @Column
  private LocalDate fechaInicio;

  public ProviniciaPorCategoria() {}

  public ProviniciaPorCategoria(LocalDate fechaInicio,
                                Provincias provincia) {
    this.fechaInicio = fechaInicio;
    this.provincia = provincia;
    this.categoria = categoria;
    this.cantidad = cantidad;
  }
}
