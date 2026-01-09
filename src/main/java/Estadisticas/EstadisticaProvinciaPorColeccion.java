package Estadisticas;

import dominio.Informacion.Coleccion;
import java.time.LocalDateTime;
import java.util.logging.Formatter;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity
public class  EstadisticaProvinciaPorColeccion extends Estadistica {
    @Column
    String provincia;

    @ManyToOne // Guardamos la referencia (FK) a la colección
    private Coleccion coleccion;
    public EstadisticaProvinciaPorColeccion() {
    }

    public EstadisticaProvinciaPorColeccion(Coleccion c, LocalDateTime fechaInicio,
                                            String provincia) {
        this.coleccion = c;
        this.fechaInicio = fechaInicio;
        this.provincia = provincia;
    }

    @Override
    public String toString() {
        return (this.provincia != null) ? this.provincia : "Sin datos";
    }

    public Coleccion getColeccion() {
        return this.coleccion;
    }

    public String getProvincia() {
        return this.provincia;
    }
}