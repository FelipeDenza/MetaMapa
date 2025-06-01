package ar.edu.utn.frba.dds.Informacion;

import java.util.List;

import ar.edu.utn.frba.dds.criterio.CriterioPertenencia;

public interface Fuente {
    List<Hecho> obtenerHechos(List<CriterioPertenencia> criterio, List<String> titulosBloqueados);
}
