package ar.edu.utn.frba.dds;

import java.util.List;
import java.util.stream.Collectors;

import ar.edu.utn.frba.dds.Informacion.Hecho;

public class FiltroPersonalizado {
    private Filtro criterio;

    public FiltroPersonalizado(Filtro criterio) {
        this.criterio = criterio;
    }

    public List<Hecho> aplicarSobre(List<Hecho> hechos) {
        return hechos.stream()
            .filter(criterio::aplica)
            .collect(Collectors.toList());
    }
}
