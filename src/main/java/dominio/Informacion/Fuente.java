package dominio.Informacion;

import java.util.List;

public interface Fuente {
    List<Hecho> leerHechos();
    boolean esExterna();

    String getNombre();
}
