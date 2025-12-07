package Estadisticas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@DiscriminatorColumn(name = "tipoEstadistica")
public abstract class Estadistica {
  @Id
  @GeneratedValue
  private Long id;
  @Column
  public LocalDateTime fechaInicio;
  //devuelve str
  // ¿en qué provincia se agrupan la mayor cantidad de hechos reportados?
  //¿Cuál es la categoría con mayor cantidad de hechos reportados?
  //¿En qué provincia se presenta la mayor cantidad de hechos de una cierta categoría?

 //devuelven int
  // ¿A qué hora del día ocurren la mayor cantidad de hechos de una cierta categoría?
  //¿Cuántas solicitudes de eliminación son spam?

    public LocalDateTime getFechaInicio() {
        return this.fechaInicio;
    }
}