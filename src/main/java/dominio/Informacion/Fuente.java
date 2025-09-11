package dominio.Informacion;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Transient;


@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Fuente {
    @Id
    @GeneratedValue
    private Long id;

    @Column
    private String nombre;

    @Column
    private Boolean esExterna;

    @Transient
    public abstract List<Hecho> leerHechos();

    public boolean esExterna(){ return esExterna; }

    public void setEsExterna(boolean esExterna){ esExterna = esExterna; }

    public String getNombre(){ return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getId() { return id; }
}
