package dominio.contribuyentePreg;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity // ver despues como agregar si tiene SINGLE_TABLE
public abstract class Contribuyente {

  @Id
  @GeneratedValue
  private Long id;

  public Contribuyente() {}
  public abstract boolean puedeEditar();
}