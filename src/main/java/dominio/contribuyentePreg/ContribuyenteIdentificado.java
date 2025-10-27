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
  private Long id_autor;

  @Column
  private LocalDateTime fechaAlta;

  public ContribuyenteIdentificado(){}

  public ContribuyenteIdentificado(String nombre, Integer edad, Long id) {
    this.nombre = nombre;
    this.edad = edad;
    this.id_autor = id;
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

  public Long getId() {
    return id_autor;
  }

}
