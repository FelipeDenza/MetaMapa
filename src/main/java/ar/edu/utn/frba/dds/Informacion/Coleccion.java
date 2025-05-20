package ar.edu.utn.frba.dds.Informacion;

import ar.edu.utn.frba.dds.criterio.CriterioPertenencia;


import java.util.List;



public class Coleccion {
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private CriterioPertenencia criterio;

    public Coleccion(String titulo, String descripcion, Fuente fuente, CriterioPertenencia criterio) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.criterio = criterio;
    }

    public List<Hecho> obtenerHechos(List<String> titulosBloqueados) {
        return fuente.obtenerHechos(criterio, titulosBloqueados);
    }
}