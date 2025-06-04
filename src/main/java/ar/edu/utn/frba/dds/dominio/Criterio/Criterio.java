package ar.edu.utn.frba.dds.dominio.Criterio;
import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;

@FunctionalInterface
public interface Criterio {
    boolean aplica(Hecho hecho);
}

