package ar.edu.utn.frba.dds.dominio.Criterio;

import java.util.List;
import java.util.stream.Collectors;

import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;

public class CriterioListaHechos {
    private Criterio criterio;

    public CriterioListaHechos(Criterio criterio) {
        this.criterio = criterio;
    }

    public List<Hecho> aplicarSobre(List<Hecho> hechos) {
        return hechos.stream()
            .filter(criterio::aplica)
            .collect(Collectors.toList());
    }
}
