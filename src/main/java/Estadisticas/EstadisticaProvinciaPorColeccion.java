package Estadisticas;

import dominio.Informacion.Ubicacion.Provincias;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class EstadisticaProvinciaPorColeccion extends Estadistica {
  @Column
  Provincias provincia;

  public EstadisticaProvinciaPorColeccion(){}
  public EstadisticaProvinciaPorColeccion(LocalDateTime fechaInicio,
                                          Provincias provincia) {
    this.fechaInicio = fechaInicio;
    this.provincia = provincia;
  }

  @Override
  public String toString() {
    return (this.provincia != null) ? this.provincia.toString() : "Sin datos";
  }
}