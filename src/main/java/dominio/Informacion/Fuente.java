package dominio.Informacion;

import java.util.List;

import dominio.Criterio.CriterioPertenencia;

public interface Fuente {
    List<Hecho> leerHechos();
}
