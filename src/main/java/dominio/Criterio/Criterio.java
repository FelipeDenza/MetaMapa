package dominio.Criterio;
import dominio.Informacion.Hecho;

@FunctionalInterface
public interface Criterio {
    boolean aplica(Hecho hecho);
}

