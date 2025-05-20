package ar.edu.utn.frba.dds.criterio;

import ar.edu.utn.frba.dds.Informacion.Hecho;

public interface  CriterioPertenencia {
    boolean aplicaA(Hecho hecho);
}
