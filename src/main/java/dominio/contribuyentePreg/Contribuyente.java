package dominio.contribuyentePreg;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public abstract class Contribuyente {

  @Id
  @GeneratedValue
  private Long id;

  public Contribuyente() {}
  public abstract boolean puedeEditar();
}