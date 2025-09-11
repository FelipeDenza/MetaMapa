package dominio.contribuyentePreg;

import javax.persistence.Embeddable;

@Embeddable
public abstract class Contribuyente {
  public abstract boolean puedeEditar();
}