package dominio.Criterio;

import dominio.Informacion.Hecho;

public interface  CriterioPertenencia {
    boolean aplicaA(Hecho hecho);
}
