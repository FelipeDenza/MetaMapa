package ar.edu.utn.frba.dds.dominio.Criterio;

import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;

public interface  CriterioPertenencia {
    boolean aplicaA(Hecho hecho);
}
