package dominio.Informacion;

import agregador.Concenso;
import java.util.List;

public interface Fuente {
    List<Hecho> leerHechos();
    boolean esExterna();
    String getNombre();
}
