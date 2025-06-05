package fuenteEstatica.dominio;

import agregador.dominio.Informacion.Hecho;
import globalDtos.HechoDto;
import java.util.List;

public interface Fuente {
    List<HechoDto> leerHechos();
}
