package dominio.Criterio;

import java.time.LocalDateTime;

import dominio.Informacion.Hecho;
import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class CriterioPorFecha extends Criterio {

    @Column
    private LocalDateTime desde;

    @Column
    private LocalDateTime hasta;

    public CriterioPorFecha() {}

    public CriterioPorFecha(LocalDateTime desde, LocalDateTime hasta) {
        this.desde = desde;
        this.hasta = hasta;
    }

    @Override
    public boolean aplica(Hecho hecho) {
        LocalDateTime fecha = hecho.getFechaDelSuceso();
        return (fecha.isEqual(desde) || fecha.isAfter(desde)) &&
               (fecha.isEqual(hasta) || fecha.isBefore(hasta));
    }
}
