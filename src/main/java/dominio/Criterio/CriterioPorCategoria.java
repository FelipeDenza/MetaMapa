package dominio.Criterio;


import dominio.Informacion.Hecho;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.MapKeyClass;

@Entity
public class CriterioPorCategoria extends Criterio {

    @Column
    private String categoria;

    public CriterioPorCategoria() {}

    public CriterioPorCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String getNombre() {
        return "Criterio Por Categoria";
    }

    @Override
    public String toString() {

        return "Categoría: " + this.categoria;
    }
    @Override
    public boolean aplica(Hecho hecho) {
        return hecho.getCategoria().equalsIgnoreCase(categoria);
    }
}
