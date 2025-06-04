package ar.edu.utn.frba.dds.dominio.Criterio;

import java.time.LocalDate;

import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;

public class CriterioPorFecha implements CriterioPertenencia {
    private LocalDate desde;
    private LocalDate hasta;

    public CriterioPorFecha(LocalDate desde, LocalDate hasta) {
        this.desde = desde;
        this.hasta = hasta;
    }

    @Override
    public boolean aplicaA(Hecho hecho) {
        LocalDate fecha = hecho.getFechaDelSuceso();
        return (fecha.isEqual(desde) || fecha.isAfter(desde)) &&
               (fecha.isEqual(hasta) || fecha.isBefore(hasta));
    }
}
