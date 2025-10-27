package dominio.Informacion;

import fuenteEstatica.adaptador.AdaptadorCsv;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoFuente")
public abstract class Fuente {
    @Id
    @GeneratedValue
    private Long id;

    @Column
    private String nombre;

    @Column
    private Boolean esExterna;

    @Column
    private String url;

    public abstract List<Hecho> leerHechos();

    public boolean esExterna(){ return esExterna; }

    public void setEsExterna(boolean esExterna){ esExterna = esExterna; }

    public String getNombre(){ return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUrl() { return url; }

    public Long getId() { return id; }

    @Override
    public String toString() {

        return "Fuente: " + this.nombre;
    }
}
