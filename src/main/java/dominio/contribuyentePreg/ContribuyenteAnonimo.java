package dominio.contribuyentePreg;

import javax.persistence.Entity;

@Entity
public class ContribuyenteAnonimo extends Contribuyente {

  @Override
  public boolean puedeEditar() {
    return false;
  }

}
