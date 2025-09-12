package dominio.contribuyentePreg;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class ContribuyenteIdentificado extends Contribuyente {

  @Column
  private String nombre;

  @Column
  private Integer edad;

  @Column
  private LocalDateTime fechaAlta;

  public ContribuyenteIdentificado(){}

  public ContribuyenteIdentificado(String nombre, Integer edad) {
    this.nombre = nombre;
    this.edad = edad;
    this.fechaAlta = LocalDateTime.now();
  }

  @Override
  public boolean puedeEditar() {
    return true;
  }

  public String getNombre() {
    return nombre;
  }

  public Integer getEdad() {
    return edad;
  }
}
