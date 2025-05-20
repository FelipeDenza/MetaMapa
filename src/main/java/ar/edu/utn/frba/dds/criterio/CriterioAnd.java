package ar.edu.utn.frba.dds.criterio;

import ar.edu.utn.frba.dds.Informacion.Hecho;

public class CriterioAnd implements CriterioPertenencia {
    private CriterioPertenencia c1;
    private CriterioPertenencia c2;

    public CriterioAnd(CriterioPertenencia c1, CriterioPertenencia c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    @Override
    public boolean aplicaA(Hecho hecho) {
        return c1.aplicaA(hecho) && c2.aplicaA(hecho);
    }
}
