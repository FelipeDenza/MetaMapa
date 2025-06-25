package dominio.Criterio;

import dominio.Informacion.Hecho;

public class CriterioVacio implements CriterioPertenencia{
  @Override
  public boolean aplicaA(Hecho hecho) {
    return true;
  }
}
