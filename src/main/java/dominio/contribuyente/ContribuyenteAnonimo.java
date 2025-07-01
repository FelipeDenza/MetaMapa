package dominio.contribuyente;

public class ContribuyenteAnonimo extends Contribuyente {

  @Override
  public boolean puedeEditar() {
    return false;
  }

}
