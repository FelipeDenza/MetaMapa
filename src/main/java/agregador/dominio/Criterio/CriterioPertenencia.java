package agregador.dominio.Criterio;

import agregador.dominio.Informacion.Hecho;

public interface  CriterioPertenencia {
    boolean aplicaA(Hecho hecho);
}
