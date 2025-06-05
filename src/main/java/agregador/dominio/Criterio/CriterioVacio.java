package agregador.dominio.Criterio;

import agregador.dominio.Informacion.Hecho;

public class CriterioVacio implements CriterioPertenencia{
  @Override
  public boolean aplicaA(Hecho hecho) {
    return true;
  }
}
