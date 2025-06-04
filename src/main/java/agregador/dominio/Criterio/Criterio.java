package agregador.dominio.Criterio;
import agregador.dominio.Informacion.Hecho;

@FunctionalInterface
public interface Criterio {
    boolean aplica(Hecho hecho);
}

