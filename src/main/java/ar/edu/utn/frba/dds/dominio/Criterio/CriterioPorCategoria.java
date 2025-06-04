package ar.edu.utn.frba.dds.dominio.Criterio;


import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;

public class CriterioPorCategoria implements CriterioPertenencia {
    private String categoria;

    public CriterioPorCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean aplicaA(Hecho hecho) {
        return hecho.getCategoria().equalsIgnoreCase(categoria);
    }
}
